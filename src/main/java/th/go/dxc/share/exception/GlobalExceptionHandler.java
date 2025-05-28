//package th.go.dxc.share.exception;
//
//import java.util.Collections;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//import org.springframework.web.server.ResponseStatusException;
//
//import th.go.dxc.app.model.ReleasedOffender2568;
//import th.go.dxc.share.commons.dto.PageDto;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//	
//	@ExceptionHandler(ResponseStatusException.class)
//    public ResponseEntity<PageDto<ReleasedOffender2568>> handleNotFound(ResponseStatusException ex) {
//        if (ex.getStatus() == HttpStatus.NOT_FOUND) {
//        	PageDto<ReleasedOffender2568> emptyPage = new PageDto<>();
//        	emptyPage.setContent(Collections.emptyList());
//        	emptyPage.setTotalPages(0);
//        	emptyPage.setSize(0);
//        	emptyPage.setTotalElements((long) 0);
//        	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(emptyPage);
//
////             return ResponseEntity.ok(emptyPage); // ✅ status 200 พร้อม body ว่าง
//        }
//        throw ex;
//    }
//}
