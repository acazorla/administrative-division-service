package com.corpcazorla.location.infrastructure.adapter.in.dto;

public class AdministrativeDivisionResponse {
    private Integer divisionId;
    private String divisionName;
    private Short levelDepth;
    private String childLabel;
    private String isoCode;
    
	public Integer getDivisionId() {
		return divisionId;
	}
	public void setDivisionId(Integer divisionId) {
		this.divisionId = divisionId;
	}
	public String getDivisionName() {
		return divisionName;
	}
	public void setDivisionName(String divisionName) {
		this.divisionName = divisionName;
	}
	public Short getLevelDepth() {
		return levelDepth;
	}
	public void setLevelDepth(Short levelDepth) {
		this.levelDepth = levelDepth;
	}
	public String getChildLabel() {
		return childLabel;
	}
	public void setChildLabel(String childLabel) {
		this.childLabel = childLabel;
	}
	public String getIsoCode() {
		return isoCode;
	}
	public void setIsoCode(String isoCode) {
		this.isoCode = isoCode;
	}

}
