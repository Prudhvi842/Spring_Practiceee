package com.example.demo;


import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private final SingletonBean singletonBean;
    private final ObjectProvider<PrototypeBean> prototypeBeanProvider;
    private final RequestBean requestBean;
    private final SessionBean sessionBean;

    public TestController(
            SingletonBean singletonBean,
            ObjectProvider<PrototypeBean> prototypeBeanProvider,
            RequestBean requestBean,
            SessionBean sessionBean) {

        this.singletonBean = singletonBean;
        this.prototypeBeanProvider = prototypeBeanProvider;
        this.requestBean = requestBean;
        this.sessionBean = sessionBean;
    }

    @GetMapping("/test")
    public String testScopes() {

        PrototypeBean p1 = prototypeBeanProvider.getObject();
        PrototypeBean p2 = prototypeBeanProvider.getObject();

        return """
               SingletonBean hash: %s
               PrototypeBean1 hash: %s
               PrototypeBean2 hash: %s
               RequestBean hash: %s
               SessionBean hash: %s
               """.formatted(
                singletonBean.hashCode(),
                p1.hashCode(),
                p2.hashCode(),
                requestBean.hashCode(),
                sessionBean.hashCode()
        );
    }
}
