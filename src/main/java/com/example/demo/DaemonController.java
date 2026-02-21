package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/daemon")
@CrossOrigin(origins = "http://localhost:3000")  // React 연결용
public class DaemonController {
	
	private static final Logger log = LoggerFactory.getLogger(DaemonController.class);

    @Autowired
    private DaemonService daemonService;

    @GetMapping("/status")
    public String getStatus() {
    	String status = daemonService.getStatus();
    	log.info("[STATUS] 현재 데몬 상태 조회 → {}", status);
        return status;
    }

    @PostMapping("/start")
    public String start() {
        log.info("[START] 데몬 시작 요청");
        String result = daemonService.start();
        log.info("[START] 데몬 시작 완료 → {}", result);
        return result;
    }

    @PostMapping("/stop")
    public String stop() {
        log.info("[STOP] 데몬 중지 요청");
        String result = daemonService.stop();
        log.info("[STOP] 데몬 중지 완료 → {}", result);
        return result;
    }
}
