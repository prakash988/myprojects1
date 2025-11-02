package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcCustomerSelectionForGridEO}</p>
 * <p>Description: Customer selection for grid EO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 13.8.2014 22:25:58
 * @version $Rev: 1521 $
 *
 */

@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerSelectionForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_SELECTION_ENTITY.CUSTOMER_SELECTION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.CUSTOMER_SELECTION_ID_FIELD_NAME, unique = true)
	private BCcDataId customerSelectionId;

	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.CUSTOMER_SELECTION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerSelectionName;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.CUSTOMER_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer customerCount;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.CUSTOMER_PERSON_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer customerPersonCount;
	
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createByUserName;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME,  insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME,  insertable = false, updatable = false)
	private Date changedAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.EXPORTED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String exportedByUserName;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_SELECTION_FOR_GRID_ENTITY.EXPORTED_AT_FIELD_NAME,  insertable = false, updatable = false)
	private Date exportedAt;
	
	/**
	 * Constructs {@link BCcCustomerSelectionForGridEO}
	 */
	public BCcCustomerSelectionForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerSelectionId();
	}

	/**
	 * @return the customerSelectionId
	 */
	public BCcDataId getCustomerSelectionId() {
		return customerSelectionId;
	}

	/**
	 * @return the mandantId
	 */
	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the mandant
	 */
	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * @return the customerSelectionName
	 */
	public String getCustomerSelectionName() {
		return customerSelectionName;
	}

	/**
	 * @return the customerCount
	 */
	public Integer getCustomerCount() {
		return customerCount;
	}

	/**
	 * @return the customerPersonCount
	 */
	public Integer getCustomerPersonCount() {
		return customerPersonCount;
	}

	/**
	 * @return the createByUserName
	 */
	public String getCreateByUserName() {
		return createByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @return the exportedByUserName
	 */
	public String getExportedByUserName() {
		return exportedByUserName;
	}

	/**
	 * @return the exportedAt
	 */
	public Date getExportedAt() {
		return exportedAt;
	}
	

}
