package com.bcpraha.prj.psafs.dal.eo.dealer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerForGridEO}
 * </p>
 * <p>
 * Description: Dealer for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 3.2.2013 20:08:58
 */

@Entity
@Table(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcDealerForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, unique = true)
	private BCcDataId dealerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDealerEO dealer;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isActive;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.KAM_SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String kamSalesAreaName;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.SALES_AREA_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String salesAreaName;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_KAM_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaKamUserName;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.RESPONSIBLE_SALES_AREA_B2B_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleSalesAreaB2bUserName;

	@Column(name = BCcgMetadata.V_DEALER_FOR_GRID_ENTITY.USED_CAR_DEALER_TYPE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String usedCarDealerTypeName;

	/**
	 * Constructs {@link BCcDealerForGridEO}
	 */
	public BCcDealerForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getDealerId();
	}

	/**
	 * @return the taskId
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return isActive;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @return the kamSalesAreaName
	 */
	public String getKamSalesAreaName() {
		return kamSalesAreaName;
	}

	/**
	 * @return the salesAreaName
	 */
	public String getSalesAreaName() {
		return salesAreaName;
	}

	/**
	 * @return the responsibleSalesAreaKamUserName
	 */
	public String getResponsibleSalesAreaKamUserName() {
		return responsibleSalesAreaKamUserName;
	}

	/**
	 * @return the responsibleSalesAreaB2bUserName
	 */
	public String getResponsibleSalesAreaB2bUserName() {
		return responsibleSalesAreaB2bUserName;
	}

	/**
	 * @return the usedCarDealerTypeName
	 */
	public String getUsedCarDealerTypeName() {
		return usedCarDealerTypeName;
	}

}
