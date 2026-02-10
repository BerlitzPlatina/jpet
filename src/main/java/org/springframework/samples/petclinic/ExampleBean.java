package org.springframework.samples.petclinic;

import org.springframework.stereotype.Component;

@Component
public class ExampleBean {

    // Number of years to calculate the Ultimate Answer

    private final int years;

    // The Answer to Life, the Universe, and Everything

    private final String ultimateAnswer;

    // 2. BẮT BUỘC: Thêm Constructor rỗng
    public ExampleBean() {
        this.years = 0;
        this.ultimateAnswer = "";
        // Spring sẽ gọi cái này trước tiên: new ExampleBean()
    }

    public ExampleBean(int years, String ultimateAnswer) {
        this.years = years;
        this.ultimateAnswer = ultimateAnswer;
    }
}