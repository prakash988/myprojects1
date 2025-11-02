package com.bcpraha.prj.sdbp.dal.eo.planning;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.BCcPlanningMonthEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUpeItemEO}
 * </p>
 * <p>
 * Description: UPE Item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.06.2020 11:28
 */
@Entity
@Table(name = BCcgMetadata.LPL_UPE_ITEM_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPL_UPE_ITEM_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPL_UPE_ITEM_ENTITY.SEQUENCE_NAME)
})
public class BCcUpeItemEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LPL_UPE_ITEM_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_ITEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_ITEM_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_ITEM_ID_NULLABLE, unique = true)
	private BCcDataId upeItemId;

	@Nullable(BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_ID_NULLABLE)
	private BCcUpeEO upe;

	@Nullable(BCcgMetadata.LPL_UPE_ITEM_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPL_UPE_ITEM_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPL_UPE_ITEM_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ITEM_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.LPL_UPE_ITEM_ENTITY.MONTH_NULLABLE)
	@Type(type = BCcPlanningMonthEnumUserType.PATH)
	@Column(name = BCcgMetadata.LPL_UPE_ITEM_ENTITY.MONTH_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ITEM_ENTITY.MONTH_NULLABLE, length = BCcgMetadata.LPL_UPE_ITEM_ENTITY.MONTH_LENGTH)
	private BCnPlanningMonth month;

	@Nullable(BCcgMetadata.LPL_UPE_ITEM_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.LPL_UPE_ITEM_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ITEM_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_NULLABLE)
	@Column(name = BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_FIELD_NAME, nullable = BCcgMetadata.LPL_UPE_ITEM_ENTITY.UPE_NULLABLE)
	private BigDecimal upeValue;

	/**
	 * Constructs {@link BCcUpeItemEO}
	 */
	public BCcUpeItemEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getUpeItemId();
	}

	/**
	 * @return the identifier of the upe item
	 */
	public BCcDataId getUpeItemId() {
		return upeItemId;
	}

	/**
	 * @return upe EO
	 */
	public BCcUpeEO getUpe() {
		return upe;
	}

	/**
	 * @param aUpe upe EO
	 */
	public void setUpe(BCcUpeEO aUpe) {
		upe = aUpe;
	}

	/**
	 * @return car model EO
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel car model EO
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return month
	 */
	public BCnPlanningMonth getMonth() {
		return month;
	}

	/**
	 * @param aMonth month
	 */
	public void setMonth(BCnPlanningMonth aMonth) {
		month = aMonth;
	}

	/**
	 * @return year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * @param aYear year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * @return upe value
	 */
	public BigDecimal getUpeValue() {
		return upeValue;
	}

	/**
	 * @param aUpeValue upe value
	 */
	public void setUpeValue(BigDecimal aUpeValue) {
		upeValue = aUpeValue;
	}
}
