package com.bcpraha.prj.sdsc.dal.eo.competition.salesman;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcSalesmanGroupEO}</p>
 * <p>Description: Salesman group definition EO</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1346 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcSalesmanGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId salesmanGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_GROUP_DEF_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_GROUP_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_GROUP_DEF_ID_NULLABLE)
	private BCcSalesmanGroupDefinitionEO salesmanGroupDefinition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	/**
	 * Constructs {@link BCcSalesmanGroupEO}
	 */
	public BCcSalesmanGroupEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSalesmanGroupId();
	}

	/**
	 * @return the salesmanGroupId
	 */
	public BCcDataId getSalesmanGroupId() {
		return salesmanGroupId;
	}

	/**
	 * @return the salesmanGroupDefinition
	 */
	public BCcSalesmanGroupDefinitionEO getSalesmanGroupDefinition() {
		return salesmanGroupDefinition;
	}

	/**
	 * @param aSalesmanGroupDefinition the salesmanGroupDefinition to set
	 */
	public void setSalesmanGroupDefinition(BCcSalesmanGroupDefinitionEO aSalesmanGroupDefinition) {
		salesmanGroupDefinition = aSalesmanGroupDefinition;
	}

	/**
	 * Gets identifier of salesman group definition
	 *
	 * @return identifier of salesman group definition
	 */
	public BCcDataId getSalesmanGroupDefinitionId() {
		if (salesmanGroupDefinition == null) {
			return null;
		}
		else {
			return salesmanGroupDefinition.getSalesmanGroupDefinitionId();
		}
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman to set
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

}
