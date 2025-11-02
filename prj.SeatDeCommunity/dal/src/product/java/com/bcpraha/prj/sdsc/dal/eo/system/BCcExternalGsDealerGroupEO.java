package com.bcpraha.prj.sdsc.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalGsDealerGroupEO}
 * </p>
 * <p>
 * Description: External GS dealer group EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/22/2018 9:47 AM
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_GS_DEALER_GROUP_ENTITY.ENTITY_NAME)
public class BCcExternalGsDealerGroupEO extends BCcCommonEO {

	@Id
	private BCcExternalGsDealerGroupPrimaryKeyEO primaryKey;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_GROUP_ENTITY.DEALER_GROUP_ID_FIELD_NAME, unique = true, insertable = false, updatable = false)
	private Long dealerGroupIdent;

	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = BCcgMetadata.V_ESR_GS_DEALER_GROUP_ENTITY.DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcExternalGsDealerEO dealer;

	@Column(name = BCcgMetadata.V_ESR_GS_DEALER_GROUP_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	/**
	 * Construct {@link BCcExternalGsDealerGroupEO}
	 */
	public BCcExternalGsDealerGroupEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return primaryKey;
	}

	/**
	 * @return the dealerGroupIdent
	 */
	public Long getDealerGroupIdent() {
		return dealerGroupIdent;
	}

	/**
	 * @return the dealer
	 */
	public BCcExternalGsDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}
}
