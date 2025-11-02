package com.bcpraha.prj.sdbp.dal.eo.car;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarEquipmentEO}
 * </p>
 * <p>
 * Description: The car equipment entity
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
 * @date 27. 10. 2014 20:12:57
 */
@Entity
@Table(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcCarEquipmentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_ID_NULLABLE, unique = true)
	private BCcDataId carEquipmentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_ID_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_ID_NULLABLE)
	private BCcCarEO car;

	@Nullable(BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_PR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_PR_CODE_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_PR_CODE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_PR_CODE_NULLABLE, length = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_PR_CODE_LENGTH)
	private String carPrCode;

	@Nullable(BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_NAME_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_NAME_NULLABLE, length = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.CAR_EQUIPMENT_NAME_LENGTH)
	private String carEquipmentName;

	@Nullable(BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.PRICE_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.PRICE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.PRICE_NULLABLE)
	private BigDecimal price;

	@Nullable(BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.IS_FROM_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.IS_FROM_ORDER_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.IS_FROM_ORDER_NULLABLE)
	private boolean isFromOrder;

	@Nullable(BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.IS_FROM_INVOICE_NULLABLE)
	@Column(name = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.IS_FROM_INVOICE_FIELD_NAME, nullable = BCcgMetadata.DCA_CAR_EQUIPMENT_ENTITY.IS_FROM_INVOICE_NULLABLE)
	private boolean isFromInvoice;

	/**
	 * Constructs {@link BCcCarEquipmentEO}
	 */
	public BCcCarEquipmentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return geCarEquipmentId();
	}

	/**
	 * @return the carEquipmentId
	 */
	public BCcDataId geCarEquipmentId() {
		return carEquipmentId;
	}

	/**
	 * @return the car
	 */
	public BCcCarEO getCar() {
		return car;
	}

	/**
	 * @param aCar the car to set
	 */
	public void setCar(BCcCarEO aCar) {
		car = aCar;
	}

	/**
	 * @return the carEquipmentCode
	 */
	public String getCarPrCode() {
		return carPrCode;
	}

	/**
	 * @param aCarEquipmentCode the carEquipmentCode to set
	 */
	public void setCarPrCode(String aCarEquipmentCode) {
		carPrCode = aCarEquipmentCode;
	}

	/**
	 * @return the carEquipmentName
	 */
	public String getCarEquipmentName() {
		return carEquipmentName;
	}

	/**
	 * @param aCarEquipmentName the carEquipmentName to set
	 */
	public void setCarEquipmentName(String aCarEquipmentName) {
		carEquipmentName = aCarEquipmentName;
	}

	/**
	 * @return the price
	 */
	public BigDecimal getPrice() {
		return price;
	}

	/**
	 * @param aPrice the price to set
	 */
	public void setPrice(BigDecimal aPrice) {
		price = aPrice;
	}

	/**
	 * @return the isFromOrder
	 */
	public boolean isFromOrder() {
		return isFromOrder;
	}

	/**
	 * @param aIsFromOrder the isFromOrder to set
	 */
	public void setFromOrder(boolean aIsFromOrder) {
		isFromOrder = aIsFromOrder;
	}

	/**
	 * @return the isFromInvoice
	 */
	public boolean isFromInvoice() {
		return isFromInvoice;
	}

	/**
	 * @param aIsFromInvoice the isFromInvoice to set
	 */
	public void setFromInvoice(boolean aIsFromInvoice) {
		isFromInvoice = aIsFromInvoice;
	}

}
