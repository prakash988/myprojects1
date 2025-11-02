package com.bcpraha.prj.psafs.dal.eo.dealer;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerSalesAreaEO}
 * </p>
 * <p>
 * Description: Dealer sales area EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2023 17:11
 */
@Entity
@Table(name = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerSalesAreaEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.DEALER_SALES_AREA_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.DEALER_SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.DEALER_SALES_AREA_ID_NULLABLE, unique = true)
	private BCcDataId dealerSalesAreaId;

	@Nullable(BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.SALES_AREA_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_DEALER_SALES_AREA_ENTITY.SALES_AREA_ID_NULLABLE)
	private BCcSalesAreaEO salesArea;

	@Nullable(BCcgMetadata.LSY_SALES_AREA_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.LSY_SALES_AREA_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.LSY_SALES_AREA_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	/**
	 * {@link BCcDealerSalesAreaEO}
	 */
	public BCcDealerSalesAreaEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getDealerSalesAreaId();
	}

	/**
	 * Gets dealer sales area id.
	 *
	 * @return the dealer sales area id
	 */
	public BCcDataId getDealerSalesAreaId() {
		return dealerSalesAreaId;
	}

	/**
	 * Gets dealer.
	 *
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * Sets dealer.
	 *
	 * @param aDealer the dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * Gets sales area.
	 *
	 * @return the sales area
	 */
	public BCcSalesAreaEO getSalesArea() {
		return salesArea;
	}

	/**
	 * Sets sales area.
	 *
	 * @param aSalesArea the sales area
	 */
	public void setSalesArea(BCcSalesAreaEO aSalesArea) {
		salesArea = aSalesArea;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}
}
