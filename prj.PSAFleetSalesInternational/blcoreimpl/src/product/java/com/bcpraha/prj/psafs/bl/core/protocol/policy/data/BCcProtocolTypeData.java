package com.bcpraha.prj.psafs.bl.core.protocol.policy.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBonusType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;

/**
 * <p>
 * Title: {@link BCcProtocolTypeData}
 * </p>
 * <p>
 * Description: Protocol Type Backup
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.07.2021 8:22
 */
@CSVContainer(autoCaptureHeader = true)
public class BCcProtocolTypeData implements BCiCommercialPolicyData {

	private String protocolTypeCode;
	private String protocolTypeName;
	private BCnProtocolBonusType protocolBonusType;
	private BCnProtocolLevel protocolLevel;
	private BCnProtocolSalesType protocolSalesType;
	private BCnProtocolBuybackType protocolBuybackType;
	private BCnProtocolCarModelSetType carModelSetType;
	private BCnProtocolCreationStrategy protocolCreationStrategy;
	private Boolean isImportedCarModelSupported;
	private Boolean isCustomCarModelSupported;
	private Boolean isCarCountRequired;
	private Boolean active;
	private BCnDataOriginType originType;

	@Override
	@CSVColumnMapping(names = "dataType", ord = 1)
	public BCnProtocolCommercialPolicyBackupDataType getDataType() {
		return BCnProtocolCommercialPolicyBackupDataType.PROTOCOL_TYPE;
	}

	/**
	 * @param aDataType the dataType
	 */
	public void setDataType(BCnProtocolCommercialPolicyBackupDataType aDataType) {
		/* !!! Do not remove !!! */
	}

	/**
	 * Gets protocol type name.
	 *
	 * @return the protocol type name
	 */
	@CSVColumnMapping(names = "protocolTypeName", ord = 2)
	public String getProtocolTypeName() {
		return protocolTypeName;
	}

	/**
	 * Sets protocol type name.
	 *
	 * @param aProtocolTypeName the a protocol type name
	 */
	public void setProtocolTypeName(String aProtocolTypeName) {
		protocolTypeName = aProtocolTypeName;
	}

	/**
	 * Gets protocol bonus type.
	 *
	 * @return the protocol bonus type
	 */
	@CSVColumnMapping(names = "protocolBonusType", ord = 3)
	public BCnProtocolBonusType getProtocolBonusType() {
		return protocolBonusType;
	}

	/**
	 * Sets protocol bonus type.
	 *
	 * @param aProtocolBonusType the a protocol bonus type
	 */
	public void setProtocolBonusType(BCnProtocolBonusType aProtocolBonusType) {
		protocolBonusType = aProtocolBonusType;
	}

	/**
	 * Gets protocol level.
	 *
	 * @return the protocol level
	 */
	@CSVColumnMapping(names = "protocolLevel", ord = 4)
	public BCnProtocolLevel getProtocolLevel() {
		return protocolLevel;
	}

	/**
	 * Sets protocol level.
	 *
	 * @param aProtocolLevel the a protocol level
	 */
	public void setProtocolLevel(BCnProtocolLevel aProtocolLevel) {
		protocolLevel = aProtocolLevel;
	}

	/**
	 * Gets protocol sales type.
	 *
	 * @return the protocol sales type
	 */
	@CSVColumnMapping(names = "protocolSalesType", ord = 5)
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * Sets protocol sales type.
	 *
	 * @param aProtocolSalesType the a protocol sales type
	 */
	public void setProtocolSalesType(BCnProtocolSalesType aProtocolSalesType) {
		protocolSalesType = aProtocolSalesType;
	}

	/**
	 * Gets protocol buyback type.
	 *
	 * @return the protocol buyback type
	 */
	@CSVColumnMapping(names = "protocolBuybackType", ord = 6)
	public BCnProtocolBuybackType getProtocolBuybackType() {
		return protocolBuybackType;
	}

	/**
	 * Sets protocol buyback type.
	 *
	 * @param aProtocolBuybackType the a protocol buyback type
	 */
	public void setProtocolBuybackType(BCnProtocolBuybackType aProtocolBuybackType) {
		protocolBuybackType = aProtocolBuybackType;
	}

	/**
	 * Gets car model set type.
	 *
	 * @return the car model set type
	 */
	@CSVColumnMapping(names = "carModelSetType", ord = 7)
	public BCnProtocolCarModelSetType getCarModelSetType() {
		return carModelSetType;
	}

	/**
	 * Sets car model set type.
	 *
	 * @param aCarModelSetType the a car model set type
	 */
	public void setCarModelSetType(BCnProtocolCarModelSetType aCarModelSetType) {
		carModelSetType = aCarModelSetType;
	}

	/**
	 * Gets protocol creation strategy.
	 *
	 * @return the protocol creation strategy
	 */
	@CSVColumnMapping(names = "protocolCreationStrategy", ord = 8)
	public BCnProtocolCreationStrategy getProtocolCreationStrategy() {
		return protocolCreationStrategy;
	}

	/**
	 * Sets protocol creation strategy.
	 *
	 * @param aProtocolCreationStrategy the a protocol creation strategy
	 */
	public void setProtocolCreationStrategy(BCnProtocolCreationStrategy aProtocolCreationStrategy) {
		protocolCreationStrategy = aProtocolCreationStrategy;
	}

	/**
	 * Gets imported car model supported.
	 *
	 * @return the imported car model supported
	 */
	@CSVColumnMapping(names = "importedCarModelSupported", ord = 9)
	public Boolean getImportedCarModelSupported() {
		return isImportedCarModelSupported;
	}

	/**
	 * Sets imported car model supported.
	 *
	 * @param aImportedCarModelSupported the a imported car model supported
	 */
	public void setImportedCarModelSupported(Boolean aImportedCarModelSupported) {
		isImportedCarModelSupported = aImportedCarModelSupported;
	}

	/**
	 * Gets custom car model supported.
	 *
	 * @return the custom car model supported
	 */
	@CSVColumnMapping(names = "customCarModelSupported", ord = 10)
	public Boolean getCustomCarModelSupported() {
		return isCustomCarModelSupported;
	}

	/**
	 * Sets custom car model supported.
	 *
	 * @param aCustomCarModelSupported the a custom car model supported
	 */
	public void setCustomCarModelSupported(Boolean aCustomCarModelSupported) {
		isCustomCarModelSupported = aCustomCarModelSupported;
	}

	/**
	 * Gets car count required.
	 *
	 * @return the car count required
	 */
	@CSVColumnMapping(names = "carCountRequired", ord = 11)
	public Boolean getCarCountRequired() {
		return isCarCountRequired;
	}

	/**
	 * Sets car count required.
	 *
	 * @param aCarCountRequired the a car count required
	 */
	public void setCarCountRequired(Boolean aCarCountRequired) {
		isCarCountRequired = aCarCountRequired;
	}

	/**
	 * Gets active.
	 *
	 * @return the active
	 */
	@CSVColumnMapping(names = "active", ord = 12)
	public Boolean getActive() {
		return active;
	}

	/**
	 * Sets active.
	 *
	 * @param aActive the a active
	 */
	public void setActive(Boolean aActive) {
		active = aActive;
	}

	/**
	 * Gets origin type.
	 *
	 * @return the origin type
	 */
	@CSVColumnMapping(names = "originType", ord = 13)
	public BCnDataOriginType getOriginType() {
		return originType;
	}

	/**
	 * Sets origin type.
	 *
	 * @param aOriginType the a origin type
	 */
	public void setOriginType(BCnDataOriginType aOriginType) {
		originType = aOriginType;
	}

	/**
	 * Gets protocol type code.
	 *
	 * @return the protocol type code
	 */
	@CSVColumnMapping(names = "year", ord = 14)
	public String getProtocolTypeCode() {
		return protocolTypeCode;
	}

	/**
	 * Sets protocol type code.
	 *
	 * @param aProtocolTypeCode the a protocol type code
	 */
	public void setProtocolTypeCode(String aProtocolTypeCode) {
		protocolTypeCode = aProtocolTypeCode;
	}

}
