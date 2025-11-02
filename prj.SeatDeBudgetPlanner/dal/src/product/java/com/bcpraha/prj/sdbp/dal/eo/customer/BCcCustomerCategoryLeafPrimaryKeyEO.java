package com.bcpraha.prj.sdbp.dal.eo.customer;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.BCcHashCodeBuilder;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryLeafPrimaryKeyEO}
 * </p>
 * <p>
 * Description: Customer category leaf primary key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 02.08.2019 16:06
 */
@Embeddable
public class BCcCustomerCategoryLeafPrimaryKeyEO implements Serializable {

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CUSTOMER_CATEGORY_ENTITY.CUSTOMER_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCU_CC_STRUCTURE_ENTITY.CC_STRUCTURE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_CATEGORY_LEAF_ENTITY.CC_STRUCTURE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerCategoryStructureId;

	/**
	 * Constructs {@link BCcCustomerCategoryLeafPrimaryKeyEO}
	 */
	public BCcCustomerCategoryLeafPrimaryKeyEO() {
		super();
	}

	/**
	 * @return the customerCategoryId
	 */
	public BCcDataId getCustomerCategoryId() {
		return customerCategoryId;
	}

	/**
	 * @return the customerCategoryStructureId
	 */
	public BCcDataId getCustomerCategoryStructureId() {
		return customerCategoryStructureId;
	}

	@Override
	public int hashCode() {
		BCcHashCodeBuilder locBuilder = new BCcHashCodeBuilder();
		locBuilder.append(customerCategoryId);
		locBuilder.append(customerCategoryStructureId);

		return locBuilder.toHashCode();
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

		BCcCustomerCategoryLeafPrimaryKeyEO other = (BCcCustomerCategoryLeafPrimaryKeyEO) aObject;
		if (!BCsObjectUtils.objectsEqual(customerCategoryId, other.getCustomerCategoryId())) {
			return false;
		}
		if (!BCsObjectUtils.objectsEqual(customerCategoryStructureId, other.getCustomerCategoryStructureId())) {
			return false;
		}
		return true;

	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	private static final long serialVersionUID = 1L;
}
