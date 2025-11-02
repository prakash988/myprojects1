package com.bcpraha.prj.psafs.dal.eo.customer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerSalesAreaEO}
 * </p>
 * <p>
 * Description: Customer sales area EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 10.9.2020 14:35:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerSalesAreaEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.CUSTOMER_SALES_AREA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.CUSTOMER_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.CUSTOMER_SALES_AREA_ID_NULLABLE, unique = true)
	private BCcDataId customerSalesAreaId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.PREFERRED_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_SALES_AREA_ENTITY.PREFERRED_SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO preferredSalesArea;

	/**
	 * Constructs {@link BCcCustomerSalesAreaEO}
	 */
	public BCcCustomerSalesAreaEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerSalesAreaId();
	}

	/**
	 * @return the customerSalesAreaId
	 */
	public BCcDataId getCustomerSalesAreaId() {
		return customerSalesAreaId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the marketMandant
	 */
	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the salesArea
	 */
	public BCcSalesAreaEO getSalesArea() {
		return salesArea;
	}

	/**
	 * @param aSalesArea the salesArea
	 */
	public void setSalesArea(BCcSalesAreaEO aSalesArea) {
		salesArea = aSalesArea;
	}

	/**
	 * @return the preferredSalesArea
	 */
	public BCcSalesAreaEO getPreferredSalesArea() {
		return preferredSalesArea;
	}

	/**
	 * @param aPreferredSalesArea the preferredSalesArea
	 */
	public void setPreferredSalesArea(BCcSalesAreaEO aPreferredSalesArea) {
		preferredSalesArea = aPreferredSalesArea;
	}

	/**
	 * @return the final KAM sales area
	 */
	public BCcSalesAreaEO getFinalSalesArea() {
		if (preferredSalesArea != null) {
			return preferredSalesArea;
		}
		else {
			return salesArea;
		}
	}

	/**
	 * @return the identifier of the final KAM sales area
	 */
	public BCcDataId getFinalSalesAreaId() {
		BCcSalesAreaEO salesAreaEO = getFinalSalesArea();
		if (salesAreaEO == null) {
			return null;
		}
		else {
			return salesAreaEO.getSalesAreaId();
		}
	}
}
