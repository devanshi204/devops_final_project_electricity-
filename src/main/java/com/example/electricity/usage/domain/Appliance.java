
package com.example.electricity.usage.domain;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "appliances")
public class Appliance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "appliance_name")
    private String applianceName;

    @Column(name = "power_rating")
    private Integer powerRating;

    @Column(name = "usage_hours")
    private BigDecimal usageHours;

    public Appliance() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getApplianceName() { return applianceName; }
    public void setApplianceName(String applianceName) {
        this.applianceName = applianceName;
    }

    public Integer getPowerRating() { return powerRating; }
    public void setPowerRating(Integer powerRating) {
        this.powerRating = powerRating;
    }

    public BigDecimal getUsageHours() { return usageHours; }
    public void setUsageHours(BigDecimal usageHours) {
        this.usageHours = usageHours;
    }
}
