package com.bcpraha.prj.sdbp.dal.eo.planning;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcValueLevelEO}</p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2009 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Revision:1.1$
 */
@Entity
@Table(name = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.SEQUENCE_NAME)
})
public class BCcValueLevelEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.VALUE_LEVEL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.VALUE_LEVEL_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.VALUE_LEVEL_ID_NULLABLE, unique = true)
	private BCcDataId valueLevelId;

	@Nullable(BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.CAR_MODEL_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	private BCcCarModelEO carModel;

	@Nullable(BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.CUSTOMER_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LPL_VALUE_LEVEL_ENTITY.CUSTOMER_CATEGORY_ID_NULLABLE)
	private BCcCustomerCategoryEO customerCategory;

	@OneToMany(mappedBy = BCcgEntityMetadata.VALUE_CONTEXT_EO.VALUE_LEVEL, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private Collection<BCcValueContextEO> valueContextCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcValueLevelEO}
	 */
	public BCcValueLevelEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getValueLevelId();
	}

	/**
	 * @return the planningYearId
	 */
	public BCcDataId getValueLevelId() {
		return valueLevelId;
	}

	/**
	 * @return the carModel
	 */
	public BCcCarModelEO getCarModel() {
		return carModel;
	}

	/**
	 * @param aCarModel the carModel
	 */
	public void setCarModel(BCcCarModelEO aCarModel) {
		carModel = aCarModel;
	}

	/**
	 * @return the customerCategory
	 */
	public BCcCustomerCategoryEO getCustomerCategory() {
		return customerCategory;
	}

	/**
	 * @param aCustomerCategory the customerCategory
	 */
	public void setCustomerCategory(BCcCustomerCategoryEO aCustomerCategory) {
		customerCategory = aCustomerCategory;
	}

	/**
	 * @return the valueContextList
	 */
	public Collection<BCcValueContextEO> getValueContextCollection() {
		return valueContextCollection;
	}
}

