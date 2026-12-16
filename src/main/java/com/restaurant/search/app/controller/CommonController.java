package com.restaurant.search.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CommonController {

  // DB送信後のレダイレクト先
  @GetMapping("/complete")
  private String complete() {
    return "complete";
  }
}
