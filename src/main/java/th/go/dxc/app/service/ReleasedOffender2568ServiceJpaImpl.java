package th.go.dxc.app.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import lombok.extern.slf4j.Slf4j;
import ma.glasnost.orika.MapperFacade;
import th.go.dxc.app.model.CaseDetail;
import th.go.dxc.app.model.JuvenileDetail;
import th.go.dxc.app.model.ReleasedOffender2568;
import th.go.dxc.app.model.ReleasedOffender2568Filter;
import th.go.dxc.app.util.ReleasedOffender2568ServiceJpaImplMapper;
import th.go.dxc.infra.connector.djopadminapi.model.request.RequesterDetails;
import th.go.dxc.infra.connector.djopadminapi.model.response.CaseDetailResponse;
import th.go.dxc.infra.connector.djopadminapi.model.response.JuvenileDetailResponse;
import th.go.dxc.infra.connector.djopadminapi.service.CmtrApiService;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568Entity;
import th.go.dxc.infra.datasources.qm.entity.ReleasedOffender2568EntityFilter;
import th.go.dxc.infra.datasources.qm.repository.ReleasedOffender2568Repository;
import th.go.dxc.share.commons.util.ObjectMapperService;

@Slf4j
public class ReleasedOffender2568ServiceJpaImpl implements ReleasedOffender2568Service {
	private final ObjectMapperService mapperService;
	private final ReleasedOffender2568Repository repository;
	private final ReleasedOffender2568ServiceJpaImplMapper mapper;
	private final CmtrApiService service;
	private final MapperFacade mapperFacade;
	
	public ReleasedOffender2568ServiceJpaImpl(ObjectMapperService mapperService
			, ReleasedOffender2568ServiceJpaImplMapper mapper
			,ReleasedOffender2568Repository repository
			,CmtrApiService service, MapperFacade mapperFacade) {
		super();
		this.mapperService = mapperService;
		this.mapper = mapper;
		this.repository = repository;
		this.service = service;
		this.mapperFacade = mapperFacade;
	}

	@Override
	public Page<ReleasedOffender2568> findAll(ReleasedOffender2568Filter filter, Pageable pageable) {
		Page<ReleasedOffender2568> resultPage = null;
		List<ReleasedOffender2568> resultList = new ArrayList<>();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		
		ReleasedOffender2568EntityFilter entityFilter = mapper.mapEntityFilter(filter);
		Pageable entityPageable = mapper.mapEntityPageable(pageable);
		Page<ReleasedOffender2568Entity> entityPage = repository.findByFilterNative(entityFilter, entityPageable);
		resultPage = mapper.mapModelPage(entityPage);
		
		if (resultPage == null || resultPage.isEmpty()) {
			List<JuvenileDetail> juvenileDetailList = findJuvenileDetail(filter.getCitizenCardNumber());
			log.info("juvenileDetailList if = {}", juvenileDetailList);
			
			List<CaseDetail> caseDetailList = new ArrayList<>();
			for (JuvenileDetail juvenileDetail : juvenileDetailList) {
				List<CaseDetail> detailList = findCaseDetail(juvenileDetail.getCmstJuvenileRef());
				if (detailList != null) {
					 caseDetailList.addAll(detailList);
				}
			}
			log.info("caseDetailList if = {}", caseDetailList);
			
			for (JuvenileDetail juvenileDetail : juvenileDetailList) {
				// หาเฉพาะ CaseDetail ที่ exitFlag = "Y" และ exitDate ล่าสุดสำหรับ juvenileDetail นี้
				Optional<CaseDetail> latestCaseOpt = caseDetailList.stream()
						.filter(cd -> "Y".equals(cd.getExitFlag()))
						.filter(cd -> cd.getExitDate() != null && !cd.getExitDate().isBlank())
						.filter(cd -> cd.getCmstJuvenileRef().equals(juvenileDetail.getCmstJuvenileRef())) // เช็คว่า caseDetail ของ juvenile นี้
						.max(Comparator.comparing(cd -> LocalDate.parse(cd.getExitDate(), formatter)));

				if (latestCaseOpt.isPresent()) {
					CaseDetail caseDetail = latestCaseOpt.get();
					
					ReleasedOffender2568 model = new ReleasedOffender2568();
					model.setCitizenCardNumber(juvenileDetail.getJvnCardId());
					model.setFirstName(juvenileDetail.getJvnFname());
					model.setLastName(juvenileDetail.getJvnLname());
					model.setUndecidedCaseId(caseDetail.getBlackCaseNum());
					model.setDecidedCaseId(caseDetail.getRedCaseNum());
					model.setAllegation(caseDetail.getAllegationName());
					model.setReleaseDetail("ปล่อยตัว");
					model.setReleaseDate(LocalDate.parse(caseDetail.getExitDate(), formatter));
					resultList.add(model);
				}
			}
			log.info("resultList if = {}", resultList);
			resultPage = new PageImpl(resultList, pageable, resultList.size());
		}
		
//		 log.debug("resultPage = {}", resultPage);
		return resultPage;
	}
	
	private List<JuvenileDetail> findJuvenileDetail(String idCardNo) {
		List<JuvenileDetail> juvenileDetailList = new ArrayList<JuvenileDetail>();
		RequesterDetails requesterDetails = new RequesterDetails();
		
		requesterDetails.setIdCardNo(idCardNo);
		JuvenileDetailResponse[] juvenileDetailResponse = service.findJuvenileDetail(requesterDetails); //เรียก service
		juvenileDetailList = mapperFacade.mapAsList(juvenileDetailResponse, JuvenileDetail.class);
//		log.info("juvenileDetailList = {}", juvenileDetailList);
		
		return juvenileDetailList;
	}
	
	private List<CaseDetail> findCaseDetail(String cmstJuvenileRef) {
		List<CaseDetail> caseDetailList = new ArrayList<CaseDetail>();
		RequesterDetails requesterDetails = new RequesterDetails();
		
		requesterDetails.setCmstJuvenileRef(cmstJuvenileRef);
		CaseDetailResponse[] caseDetailResponse = service.findCaseDetail(requesterDetails); //เรียก service
		caseDetailList = mapperFacade.mapAsList(caseDetailResponse, CaseDetail.class);
//		log.info("caseDetailList = {}", caseDetailList);
		
		return caseDetailList;
	}
}
