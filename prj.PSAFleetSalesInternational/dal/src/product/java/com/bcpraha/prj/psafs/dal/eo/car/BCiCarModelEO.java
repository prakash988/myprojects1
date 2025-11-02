package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.Collection;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiDataOriginDependentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;

/**
 * <p>
 * Title: {@link BCiCarModelEO}
 * </p>
 * <p>
 * Description: Car Model EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.11.2020 14:05
 */
public interface BCiCarModelEO extends BCiMarketMandantDependentEO, BCiDataOriginDependentEO {

	/**
	 * @return data id
	 */
	BCcDataId getDataId();

	/**
	 * @return the carModelId
	 */
	BCcDataId getCarModelId();

	/**
	 * @param aMarketMandant the marketMandant
	 */
	void setMarketMandant(BCcMarketMandantEO aMarketMandant);

	/**
	 * @param aOriginType origin type
	 */
	void setOriginType(BCnDataOriginType aOriginType);

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @param aYear the year
	 */
	void setYear(Integer aYear);

	/**
	 * @return the carModelCode
	 */
	String getCarModelCode();

	/**
	 * @param aCarModelCode the carModelCode to set
	 */
	void setCarModelCode(String aCarModelCode);

	/**
	 * @return the carModelName
	 */
	String getCarModelName();

	/**
	 * @param aCarModelName the carModelName to set
	 */
	void setCarModelName(String aCarModelName);

	/**
	 * @return the carModelDescription
	 */
	String getCarModelDescription();

	/**
	 * @param aCarModelDescription the carModelDescription to set
	 */
	void setCarModelDescription(String aCarModelDescription);

	/**
	 * @return the car model type
	 */
	BCnCarModelType getCarModelType();

	/**
	 * @param aCarModelType the car model type
	 */
	void setCarModelType(BCnCarModelType aCarModelType);

	/**
	 * @return the car model definition type
	 */
	BCnCarModelDefinitionType getCarModelDefinitionType();

	/**
	 * @param aCarModelDefinitionType the car model definition type
	 */
	void setCarModelDefinitionType(BCnCarModelDefinitionType aCarModelDefinitionType);


	/**
	 * @return car model version code
	 */
	String getCarModelVersionCode();

	/**
	 * @param aCarModelVersionCode car model version code
	 */
	void setCarModelVersionCode(String aCarModelVersionCode);

	/**
	 * @return fullcarModelVersionCode
	 */
	String getFullCarModelVersionCode();

	/**
	 * @param aFullCarModelVersionCode fullCarModelVersionCode
	 */
	void setFullCarModelVersionCode(String aFullCarModelVersionCode);

	/**
	 * @return the activity flag
	 */
	boolean isActive();

	/**
	 * @param aActive the activity flag
	 */
	void setActive(boolean aActive);

	/**
	 * @return the specific car model flag
	 */
	boolean isSpecificCarModel();

	/**
	 * @param aSpecificCarModel the specific car model flag
	 */
	void setSpecificCarModel(boolean aSpecificCarModel);

	/**
	 * @return the car model state
	 */
	BCnCarModelAttributeState getState();

	/**
	 * @param aState the car model state
	 */
	void setState(BCnCarModelAttributeState aState);

	/**
	 * @return the significant flag
	 */
	Boolean getSignificant();

	/**
	 * @param aSignificant the significant flag
	 */
	void setSignificant(Boolean aSignificant);

	/**
	 * @return is update enabled
	 */
	boolean isUpdateEnabled();

	/**
	 * @param aUpdateEnabled the update enabled
	 */
	void setUpdateEnabled(boolean aUpdateEnabled);

	/**
	 * @return the carModelOptionDataGenerated
	 */
	boolean isCarModelOptionDataGenerated();

	/**
	 * @param aCarModelOptionDataGenerated the carModelOptionDataGenerated
	 */
	void setCarModelOptionDataGenerated(boolean aCarModelOptionDataGenerated);

	/**
	 * @return the carModelVersionDataGenerated
	 */
	boolean isCarModelVersionDataGenerated();

	/**
	 * @param aCarModelVersionDataGenerated the carModelVersionDataGenerated
	 */
	void setCarModelVersionDataGenerated(boolean aCarModelVersionDataGenerated);

	/**
	 * @return the defaultCarModelVersion
	 */
	BCcCarModelVersionEO getDefaultCarModelVersion();

	/**
	 * @param aDefaultCarModelVersion the defaultCarModelVersion
	 */
	void setDefaultCarModelVersion(BCcCarModelVersionEO aDefaultCarModelVersion);

	/**
	 * @return the created by user
	 */
	BCcUserEO getCreatedBy();

	/**
	 * @param aCreatedBy the created by
	 */
	void setCreatedBy(BCcUserEO aCreatedBy);

	/**
	 * @return the created at
	 */
	Date getCreatedAt();

	/**
	 * @param aCreatedAt the created at
	 */
	void setCreatedAt(Date aCreatedAt);

	/**
	 * @return the changed by user
	 */
	BCcUserEO getChangedBy();

	/**
	 * @param aChangedBy the changed by user
	 */
	void setChangedBy(BCcUserEO aChangedBy);

	/**
	 * @return the changed at
	 */
	Date getChangedAt();

	/**
	 * @param aChangedAt the changed at
	 */
	void setChangedAt(Date aChangedAt);

	/**
	 * @return the car model attribute collection
	 */
	Collection<BCcCarModelAttributeEO> getCarModelAttributeCollection();

	/**
	 * @return car model attribute collection
	 */
	Collection<BCcCarModelOptionEO> getCarModelOptionCollection();

	/**
	 * @return car model version collection
	 */
	Collection<BCcCarModelVersionEO> getCarModelVersionCollection();

	/**
	 * @return the change timestamp
	 */
	Long getChangeTimestamp();

}
