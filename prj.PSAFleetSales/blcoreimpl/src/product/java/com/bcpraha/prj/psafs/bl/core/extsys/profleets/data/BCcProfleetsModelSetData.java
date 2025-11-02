package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcProfleetsModelSetData}
 * </p>
 * <p>
 * Description: Profleets model set data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 14:08
 */
public class BCcProfleetsModelSetData implements BCiProfleetsModelSetData {

	private String countryCode;
	private String brandCode;
	private String movementCode;

	private BCcDataId modelSetId;
	private String modelSetName;
	private String manufacturingCode;
	private String family;
	private Boolean isBodyType;
	private String bodyType1;
	private String bodyType2;
	private String bodyType3;
	private String bodyType4;
	private String bodyType5;
	private Boolean isTrimLevel;
	private String trimLevel1;
	private String trimLevel2;
	private String trimLevel3;
	private String trimLevel4;
	private String trimLevel5;
	private Boolean isEngine;
	private String engine1;
	private String engine2;
	private String engine3;
	private String engine4;
	private String engine5;
	private Boolean isGearBox;
	private String gearBox1;
	private String gearBox2;
	private String gearBox3;
	private String gearBox4;
	private String gearBox5;
	private Boolean isBaseConception;
	private String baseConception1;
	private String baseConception2;
	private String baseConception3;
	private String baseConception4;
	private String baseConception5;
	private Boolean isCustomer;
	private String customer1;
	private String customer2;
	private String customer3;
	private String customer4;
	private String customer5;
	private Boolean isModelYear;
	private String modelYear1;
	private String modelYear2;
	private String modelYear3;
	private String modelYear4;
	private String modelYear5;
	private Boolean isEnergy;
	private String energy1;
	private String energy2;
	private String energy3;
	private String energy4;
	private String energy5;
	private String filler;

	@Override
	public String getCountryCode() {
		return countryCode;
	}

	/**
	 * Sets countryCode
	 *
	 * @param aCountryCode countryCode
	 */
	public void setCountryCode(String aCountryCode) {
		countryCode = aCountryCode;
	}

	@Override
	public String getBrandCode() {
		return brandCode;
	}

	/**
	 * Sets brandCode
	 *
	 * @param aBrandCode brandCode
	 */
	public void setBrandCode(String aBrandCode) {
		brandCode = aBrandCode;
	}

	@Override
	public String getMovementCode() {
		return movementCode;
	}

	/**
	 * Sets movementCode
	 *
	 * @param aMovementCode movementCode
	 */
	public void setMovementCode(String aMovementCode) {
		movementCode = aMovementCode;
	}

	@Override
	public BCcDataId getModelSetId() {
		return modelSetId;
	}

	/**
	 * Sets modelSetId
	 *
	 * @param aModelSetId modelSetId
	 */
	public void setModelSetId(BCcDataId aModelSetId) {
		modelSetId = aModelSetId;
	}

	@Override
	public String getModelSetName() {
		return modelSetName;
	}

	/**
	 * Sets modelSetName
	 *
	 * @param aModelSetName modelSetName
	 */
	public void setModelSetName(String aModelSetName) {
		modelSetName = aModelSetName;
	}

	@Override
	public String getManufacturingCode() {
		return manufacturingCode;
	}

	/**
	 * Sets manufacturingCode
	 *
	 * @param aManufacturingCode manufacturingCode
	 */
	public void setManufacturingCode(String aManufacturingCode) {
		manufacturingCode = aManufacturingCode;
	}

	@Override
	public String getFamily() {
		return family;
	}

	/**
	 * Sets family
	 *
	 * @param aFamily family
	 */
	public void setFamily(String aFamily) {
		family = aFamily;
	}

	@Override
	public Boolean getBodyType() {
		return isBodyType;
	}

	/**
	 * Sets isBodyType
	 *
	 * @param aBodyType isBodyType
	 */
	public void setBodyType(Boolean aBodyType) {
		isBodyType = aBodyType;
	}

	@Override
	public String getBodyType1() {
		return bodyType1;
	}

	/**
	 * Sets bodyType1
	 *
	 * @param aBodyType1 bodyType1
	 */
	public void setBodyType1(String aBodyType1) {
		bodyType1 = aBodyType1;
	}

	@Override
	public String getBodyType2() {
		return bodyType2;
	}

	/**
	 * Sets bodyType2
	 *
	 * @param aBodyType2 bodyType2
	 */
	public void setBodyType2(String aBodyType2) {
		bodyType2 = aBodyType2;
	}

	@Override
	public String getBodyType3() {
		return bodyType3;
	}

	/**
	 * Sets bodyType3
	 *
	 * @param aBodyType3 bodyType3
	 */
	public void setBodyType3(String aBodyType3) {
		bodyType3 = aBodyType3;
	}

	@Override
	public String getBodyType4() {
		return bodyType4;
	}

	/**
	 * Sets bodyType4
	 *
	 * @param aBodyType4 bodyType4
	 */
	public void setBodyType4(String aBodyType4) {
		bodyType4 = aBodyType4;
	}

	@Override
	public String getBodyType5() {
		return bodyType5;
	}

	/**
	 * Sets bodyType5
	 *
	 * @param aBodyType5 bodyType5
	 */
	public void setBodyType5(String aBodyType5) {
		bodyType5 = aBodyType5;
	}

	@Override
	public Boolean getTrimLevel() {
		return isTrimLevel;
	}

	/**
	 * Sets isTrimLevel
	 *
	 * @param aTrimLevel isTrimLevel
	 */
	public void setTrimLevel(Boolean aTrimLevel) {
		isTrimLevel = aTrimLevel;
	}

	@Override
	public String getTrimLevel1() {
		return trimLevel1;
	}

	/**
	 * Sets trimLevel1
	 *
	 * @param aTrimLevel1 trimLevel1
	 */
	public void setTrimLevel1(String aTrimLevel1) {
		trimLevel1 = aTrimLevel1;
	}

	@Override
	public String getTrimLevel2() {
		return trimLevel2;
	}

	/**
	 * Sets trimLevel2
	 *
	 * @param aTrimLevel2 trimLevel2
	 */
	public void setTrimLevel2(String aTrimLevel2) {
		trimLevel2 = aTrimLevel2;
	}

	@Override
	public String getTrimLevel3() {
		return trimLevel3;
	}

	/**
	 * Sets trimLevel3
	 *
	 * @param aTrimLevel3 trimLevel3
	 */
	public void setTrimLevel3(String aTrimLevel3) {
		trimLevel3 = aTrimLevel3;
	}

	@Override
	public String getTrimLevel4() {
		return trimLevel4;
	}

	/**
	 * Sets trimLevel4
	 *
	 * @param aTrimLevel4 trimLevel4
	 */
	public void setTrimLevel4(String aTrimLevel4) {
		trimLevel4 = aTrimLevel4;
	}

	@Override
	public String getTrimLevel5() {
		return trimLevel5;
	}

	/**
	 * Sets trimLevel5
	 *
	 * @param aTrimLevel5 trimLevel5
	 */
	public void setTrimLevel5(String aTrimLevel5) {
		trimLevel5 = aTrimLevel5;
	}

	@Override
	public Boolean getEngine() {
		return isEngine;
	}

	/**
	 * Sets isEngine
	 *
	 * @param aEngine isEngine
	 */
	public void setEngine(Boolean aEngine) {
		isEngine = aEngine;
	}

	@Override
	public String getEngine1() {
		return engine1;
	}

	/**
	 * Sets engine1
	 *
	 * @param aEngine1 engine1
	 */
	public void setEngine1(String aEngine1) {
		engine1 = aEngine1;
	}

	@Override
	public String getEngine2() {
		return engine2;
	}

	/**
	 * Sets engine2
	 *
	 * @param aEngine2 engine2
	 */
	public void setEngine2(String aEngine2) {
		engine2 = aEngine2;
	}

	@Override
	public String getEngine3() {
		return engine3;
	}

	/**
	 * Sets engine3
	 *
	 * @param aEngine3 engine3
	 */
	public void setEngine3(String aEngine3) {
		engine3 = aEngine3;
	}

	@Override
	public String getEngine4() {
		return engine4;
	}

	/**
	 * Sets engine4
	 *
	 * @param aEngine4 engine4
	 */
	public void setEngine4(String aEngine4) {
		engine4 = aEngine4;
	}

	@Override
	public String getEngine5() {
		return engine5;
	}

	/**
	 * Sets engine5
	 *
	 * @param aEngine5 engine5
	 */
	public void setEngine5(String aEngine5) {
		engine5 = aEngine5;
	}

	@Override
	public Boolean getGearBox() {
		return isGearBox;
	}

	/**
	 * Sets isGearBox
	 *
	 * @param aGearBox isGearBox
	 */
	public void setGearBox(Boolean aGearBox) {
		isGearBox = aGearBox;
	}

	@Override
	public String getGearBox1() {
		return gearBox1;
	}

	/**
	 * Sets gearBox1
	 *
	 * @param aGearBox1 gearBox1
	 */
	public void setGearBox1(String aGearBox1) {
		gearBox1 = aGearBox1;
	}

	@Override
	public String getGearBox2() {
		return gearBox2;
	}

	/**
	 * Sets gearBox2
	 *
	 * @param aGearBox2 gearBox2
	 */
	public void setGearBox2(String aGearBox2) {
		gearBox2 = aGearBox2;
	}

	@Override
	public String getGearBox3() {
		return gearBox3;
	}

	/**
	 * Sets gearBox3
	 *
	 * @param aGearBox3 gearBox3
	 */
	public void setGearBox3(String aGearBox3) {
		gearBox3 = aGearBox3;
	}

	@Override
	public String getGearBox4() {
		return gearBox4;
	}

	/**
	 * Sets gearBox4
	 *
	 * @param aGearBox4 gearBox4
	 */
	public void setGearBox4(String aGearBox4) {
		gearBox4 = aGearBox4;
	}

	@Override
	public String getGearBox5() {
		return gearBox5;
	}

	/**
	 * Sets gearBox5
	 *
	 * @param aGearBox5 gearBox5
	 */
	public void setGearBox5(String aGearBox5) {
		gearBox5 = aGearBox5;
	}

	@Override
	public Boolean getBaseConception() {
		return isBaseConception;
	}

	/**
	 * Sets isBaseConception
	 *
	 * @param aBaseConception isBaseConception
	 */
	public void setBaseConception(Boolean aBaseConception) {
		isBaseConception = aBaseConception;
	}

	@Override
	public String getBaseConception1() {
		return baseConception1;
	}

	/**
	 * Sets baseConception1
	 *
	 * @param aBaseConception1 baseConception1
	 */
	public void setBaseConception1(String aBaseConception1) {
		baseConception1 = aBaseConception1;
	}

	@Override
	public String getBaseConception2() {
		return baseConception2;
	}

	/**
	 * Sets baseConception2
	 *
	 * @param aBaseConception2 baseConception2
	 */
	public void setBaseConception2(String aBaseConception2) {
		baseConception2 = aBaseConception2;
	}

	@Override
	public String getBaseConception3() {
		return baseConception3;
	}

	/**
	 * Sets baseConception3
	 *
	 * @param aBaseConception3 baseConception3
	 */
	public void setBaseConception3(String aBaseConception3) {
		baseConception3 = aBaseConception3;
	}

	@Override
	public String getBaseConception4() {
		return baseConception4;
	}

	/**
	 * Sets baseConception4
	 *
	 * @param aBaseConception4 baseConception4
	 */
	public void setBaseConception4(String aBaseConception4) {
		baseConception4 = aBaseConception4;
	}

	@Override
	public String getBaseConception5() {
		return baseConception5;
	}

	/**
	 * Sets baseConception5
	 *
	 * @param aBaseConception5 baseConception5
	 */
	public void setBaseConception5(String aBaseConception5) {
		baseConception5 = aBaseConception5;
	}

	@Override
	public Boolean getCustomer() {
		return isCustomer;
	}

	/**
	 * Sets isCustomer
	 *
	 * @param aCustomer isCustomer
	 */
	public void setCustomer(Boolean aCustomer) {
		isCustomer = aCustomer;
	}

	@Override
	public String getCustomer1() {
		return customer1;
	}

	/**
	 * Sets customer1
	 *
	 * @param aCustomer1 customer1
	 */
	public void setCustomer1(String aCustomer1) {
		customer1 = aCustomer1;
	}

	@Override
	public String getCustomer2() {
		return customer2;
	}

	/**
	 * Sets customer2
	 *
	 * @param aCustomer2 customer2
	 */
	public void setCustomer2(String aCustomer2) {
		customer2 = aCustomer2;
	}

	@Override
	public String getCustomer3() {
		return customer3;
	}

	/**
	 * Sets customer3
	 *
	 * @param aCustomer3 customer3
	 */
	public void setCustomer3(String aCustomer3) {
		customer3 = aCustomer3;
	}

	@Override
	public String getCustomer4() {
		return customer4;
	}

	/**
	 * Sets customer4
	 *
	 * @param aCustomer4 customer4
	 */
	public void setCustomer4(String aCustomer4) {
		customer4 = aCustomer4;
	}

	@Override
	public String getCustomer5() {
		return customer5;
	}

	/**
	 * Sets customer5
	 *
	 * @param aCustomer5 customer5
	 */
	public void setCustomer5(String aCustomer5) {
		customer5 = aCustomer5;
	}

	@Override
	public Boolean getModelYear() {
		return isModelYear;
	}

	/**
	 * Sets isModelYear
	 *
	 * @param aModelYear isModelYear
	 */
	public void setModelYear(Boolean aModelYear) {
		isModelYear = aModelYear;
	}

	@Override
	public String getModelYear1() {
		return modelYear1;
	}

	/**
	 * Sets modelYear1
	 *
	 * @param aModelYear1 modelYear1
	 */
	public void setModelYear1(String aModelYear1) {
		modelYear1 = aModelYear1;
	}

	@Override
	public String getModelYear2() {
		return modelYear2;
	}

	/**
	 * Sets modelYear2
	 *
	 * @param aModelYear2 modelYear2
	 */
	public void setModelYear2(String aModelYear2) {
		modelYear2 = aModelYear2;
	}

	@Override
	public String getModelYear3() {
		return modelYear3;
	}

	/**
	 * Sets modelYear3
	 *
	 * @param aModelYear3 modelYear3
	 */
	public void setModelYear3(String aModelYear3) {
		modelYear3 = aModelYear3;
	}

	@Override
	public String getModelYear4() {
		return modelYear4;
	}

	/**
	 * Sets modelYear4
	 *
	 * @param aModelYear4 modelYear4
	 */
	public void setModelYear4(String aModelYear4) {
		modelYear4 = aModelYear4;
	}

	@Override
	public String getModelYear5() {
		return modelYear5;
	}

	/**
	 * Sets modelYear5
	 *
	 * @param aModelYear5 modelYear5
	 */
	public void setModelYear5(String aModelYear5) {
		modelYear5 = aModelYear5;
	}

	@Override
	public Boolean getEnergy() {
		return isEnergy;
	}

	/**
	 * Sets isEnergy
	 *
	 * @param aEnergy isEnergy
	 */
	public void setEnergy(Boolean aEnergy) {
		isEnergy = aEnergy;
	}

	@Override
	public String getEnergy1() {
		return energy1;
	}

	/**
	 * Sets energy1
	 *
	 * @param aEnergy1 energy1
	 */
	public void setEnergy1(String aEnergy1) {
		energy1 = aEnergy1;
	}

	@Override
	public String getEnergy2() {
		return energy2;
	}

	/**
	 * Sets energy2
	 *
	 * @param aEnergy2 energy2
	 */
	public void setEnergy2(String aEnergy2) {
		energy2 = aEnergy2;
	}

	@Override
	public String getEnergy3() {
		return energy3;
	}

	/**
	 * Sets energy3
	 *
	 * @param aEnergy3 energy3
	 */
	public void setEnergy3(String aEnergy3) {
		energy3 = aEnergy3;
	}

	@Override
	public String getEnergy4() {
		return energy4;
	}

	/**
	 * Sets energy4
	 *
	 * @param aEnergy4 energy4
	 */
	public void setEnergy4(String aEnergy4) {
		energy4 = aEnergy4;
	}

	@Override
	public String getEnergy5() {
		return energy5;
	}

	/**
	 * Sets energy5
	 *
	 * @param aEnergy5 energy5
	 */
	public void setEnergy5(String aEnergy5) {
		energy5 = aEnergy5;
	}

	@Override
	public String getFiller() {
		return filler;
	}

	/**
	 * Sets filler
	 *
	 * @param aFiller filler
	 */
	public void setFiller(String aFiller) {
		filler = aFiller;
	}
}
