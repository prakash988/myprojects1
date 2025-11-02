package com.bcpraha.prj.sdbp.dal.eo.car;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalDwhCarEquipmentEO}
 * </p>
 * <p>
 * Description: The external DWH car equipment entity
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 13. 11. 2014 12:19:57
 */
@Entity
@Table(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.ENTITY_NAME)
public class BCcExternalDwhCarEquipmentEO extends BCcCommonEO {

	@Id
	private BCcExternalDwhCarEquipmentPrimaryKeyEO primaryKey;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumns(value = {
			@JoinColumn(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false),
			@JoinColumn(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	})
	private BCcExternalDwhCarEO car;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String carEquipmentCode;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String carEquipmentName;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal price;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.IS_FROM_ORDER_FIELD_NAME, insertable = false, updatable = false)
	private boolean isFromOrder;

	@Column(name = BCcgMetadata.V_ESR_DWH_CAR_EQUIPMENT_ENTITY.IS_FROM_INVOICE_FIELD_NAME, insertable = false, updatable = false)
	private boolean isFromInvoice;

	/**
	 * Constructs {@link BCcExternalDwhCarEquipmentEO}
	 */
	public BCcExternalDwhCarEquipmentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return primaryKey;
	}

	/**
	 * @return the car
	 */
	public BCcExternalDwhCarEO getCar() {
		return car;
	}

	/**
	 * @return the commissionNumber
	 */
	public String getCommissionNumber() {
		return commissionNumber;
	}

	/**
	 * @return the commissionYear
	 */
	public Integer getCommissionYear() {
		return commissionYear;
	}

	/**
	 * @return the carEquipmentCode
	 */
	public String getCarEquipmentCode() {
		return carEquipmentCode;
	}

	/**
	 * @return the carEquipmentName
	 */
	public String getCarEquipmentName() {
		return carEquipmentName;
	}

	/**
	 * @return the price
	 */
	public BigDecimal getPrice() {
		return price;
	}

	/**
	 * @return the isFromOrder
	 */
	public boolean isFromOrder() {
		return isFromOrder;
	}

	/**
	 * @return the isFromInvoice
	 */
	public boolean isFromInvoice() {
		return isFromInvoice;
	}

}
