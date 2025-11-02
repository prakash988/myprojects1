package com.bcpraha.prj.psafs.bl.facade.protocol.carmodel;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelVersionData;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionTransactionEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelVersionData}
 * </p>
 * <p>
 * Description: Protocol request car model version data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.03.2022 10:56
 */
public class BCcProtocolRequestCarModelVersionData
		implements BCiProtocolRequestCarModelVersionData, BCiCarModelVersionAssignmentTOResolver.BCiCarModelVersionEffectiveData {

	private final BCcDataId carModelVersionId;
	private final Boolean currentSelected;
	private final Integer currentCarCount;
	private Boolean selected;
	private Integer carCount;
	private Boolean isDeleted;
	private final Date createDate;

	/**
	 * @param aCarModelVersionId car model version id
	 */
	public BCcProtocolRequestCarModelVersionData(BCcDataId aCarModelVersionId) {
		this(null, null, aCarModelVersionId);
	}

	/**
	 * @param aProtocolRequestCarModelVersionEO protocol request car model version EO
	 */
	public BCcProtocolRequestCarModelVersionData(BCcProtocolRequestCarModelVersionEO aProtocolRequestCarModelVersionEO) {
		this(aProtocolRequestCarModelVersionEO, null, null);
	}

	/**
	 * @param aProtocolRequestCarModelVersionTransactionEO protocol request car model version data
	 */
	public BCcProtocolRequestCarModelVersionData(BCcProtocolRequestCarModelVersionTransactionEO aProtocolRequestCarModelVersionTransactionEO) {
		this(null, aProtocolRequestCarModelVersionTransactionEO, null);
	}

	private BCcProtocolRequestCarModelVersionData(
			BCcProtocolRequestCarModelVersionEO aProtocolRequestCarModelVersionEO,
			BCcProtocolRequestCarModelVersionTransactionEO aProtocolRequestCarModelVersionTransactionEO,
			BCcDataId aCarModelVersionId) {

		BCcProtocolRequestCarModelVersionEO protocolRequestCarModelVersionEO;
		if (aProtocolRequestCarModelVersionTransactionEO != null) {
			protocolRequestCarModelVersionEO = aProtocolRequestCarModelVersionTransactionEO.getProtocolRequestCarModelVersion();

			if (protocolRequestCarModelVersionEO != null) {
				carModelVersionId = protocolRequestCarModelVersionEO.getCarModelVersionId();
				currentSelected = protocolRequestCarModelVersionEO.getCurrentSelected();
				currentCarCount = protocolRequestCarModelVersionEO.getCurrentCarCount();
			}
			else {
				carModelVersionId = aProtocolRequestCarModelVersionTransactionEO.getCarModelVersion().getCarModelVersionId();
				currentSelected = null;
				currentCarCount = null;
			}

			selected = aProtocolRequestCarModelVersionTransactionEO.getSelected();
			carCount = aProtocolRequestCarModelVersionTransactionEO.getCarCount();
			isDeleted = aProtocolRequestCarModelVersionTransactionEO.isDeleted();
			createDate = aProtocolRequestCarModelVersionTransactionEO.getCreateDate();
		}
		else if (aProtocolRequestCarModelVersionEO != null) {
			carModelVersionId = aProtocolRequestCarModelVersionEO.getCarModelVersionId();
			currentSelected = aProtocolRequestCarModelVersionEO.getCurrentSelected();
			currentCarCount = aProtocolRequestCarModelVersionEO.getCurrentCarCount();
			selected = aProtocolRequestCarModelVersionEO.getSelected();
			carCount = aProtocolRequestCarModelVersionEO.getCarCount();
			isDeleted = aProtocolRequestCarModelVersionEO.getDeleted();
			createDate = null;
		}
		else if (aCarModelVersionId != null) {
			carModelVersionId = aCarModelVersionId;
			currentSelected = null;
			currentCarCount = null;
			selected = null;
			carCount = null;
			isDeleted = null;
			createDate = null;
		}
		else {
			throw new IllegalArgumentException("All data sources are empty!");
		}

	}

	@Override
	public BCcDataId getCarModelVersionId() {
		return carModelVersionId;
	}

	@Override
	public Boolean getSelected() {
		return selected;
	}

	@Override
	public Boolean isSelected() {
		return selected;
	}

	/**
	 * @param aSelected selected
	 */
	public void setSelected(Boolean aSelected) {
		selected = aSelected;
	}

	@Override
	public Boolean getCurrentSelected() {
		return currentSelected;
	}

	@Override
	public Integer getCurrentCarCount() {
		return currentCarCount;
	}

	@Override
	public Integer getCarCount() {
		return carCount;
	}

	/**
	 * @param aCarCount car count
	 */
	public void setCarCount(Integer aCarCount) {
		carCount = aCarCount;
	}

	@Override
	public Boolean getDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted deleted
	 */
	public void setDeleted(Boolean aDeleted) {
		isDeleted = aDeleted;
	}

	@Override
	public Date getCreateDate() {
		return createDate;
	}

}
