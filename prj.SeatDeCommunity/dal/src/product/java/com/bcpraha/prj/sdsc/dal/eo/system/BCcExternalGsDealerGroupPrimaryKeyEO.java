package com.bcpraha.prj.sdsc.dal.eo.system;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalGsDealerGroupPrimaryKeyEO}
 * </p>
 * <p>
 * Description: External DWH user role EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 9:52 AM
 */
@Embeddable
public class BCcExternalGsDealerGroupPrimaryKeyEO implements Serializable {

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_GROUP_ENTITY.DEALER_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long dealerGroupIdent;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_GROUP_ENTITY.DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private Long dealerIdent;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_GROUP_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	/**
	 * Construct {@link BCcExternalGsDealerGroupPrimaryKeyEO}
	 */
	public BCcExternalGsDealerGroupPrimaryKeyEO() {
		super();
	}

	/**
	 * @return the dealerGroupIdent
	 */
	public Long getDealerGroupIdent() {
		return dealerGroupIdent;
	}

	/**
	 * @return the dealerIdent
	 */
	public Long getDealerIdent() {
		return dealerIdent;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	@Override
	public boolean equals(Object aObject) {
		if (this == aObject) {
			return true;
		}
		if (aObject == null) {
			return false;
		}
		if (!(this.getClass().equals(aObject.getClass()))) {
			return false;
		}
		BCcExternalGsDealerGroupPrimaryKeyEO locOther = (BCcExternalGsDealerGroupPrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(dealerGroupIdent, locOther.getDealerGroupIdent())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(dealerIdent, locOther.getDealerIdent())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(year, locOther.getYear())) {
			return false;
		}
		return true;
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder locBuilder = new BCcHashCodeBuilder();
		locBuilder.append(dealerGroupIdent);
		locBuilder.append(dealerIdent);
		locBuilder.append(year);

		return locBuilder.toHashCode();
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;
}
