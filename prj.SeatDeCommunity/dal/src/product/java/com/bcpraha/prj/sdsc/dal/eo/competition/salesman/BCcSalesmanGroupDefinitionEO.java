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
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcSalesmanGroupDefinitionEO}</p>
 * <p>Description: Salesman group definition EO</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1720 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SEQUENCE_NAME)
})
public class BCcSalesmanGroupDefinitionEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_DEF_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_DEF_ID_NULLABLE, unique = true)
	private BCcDataId salesmanGroupDefinitionId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALE_EVALUATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	private BCcSaleEvaluationGroupEO saleEvaluationGroup;

	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_NAME_NULLABLE, length = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_NAME_LENGTH)
	private String salesmanGroupName;

	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_SHORT_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_SHORT_NAME_NULLABLE, length = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_SHORT_NAME_LENGTH)
	private String salesmanGroupShortName;

	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_TYPE_NULLABLE, length = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_TYPE_LENGTH)
	@Type(type = BCcSalesmanTypeEnumUserType.PATH)
	private BCnSalesmanType salesmanType;

	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.MIN_SALES_TARGET_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.MIN_SALES_TARGET_NULLABLE)
	private Integer minSalesTarget;

	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.MAX_SALES_TARGET_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.MAX_SALES_TARGET_NULLABLE)
	private Integer maxSalesTarget;

	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.TOP_SALESMEN_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.TOP_SALESMEN_COUNT_NULLABLE)
	private Integer topSalesmenCount;

	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.TOP_SALESMEN_MIN_POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.TOP_SALESMEN_MIN_POINTS_NULLABLE)
	private Integer topSalesmenMinPoints;

	@Column(name = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.TOP_SALESMEN_HIGHLIGHT_POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.TOP_SALESMEN_HIGHLIGHT_POINTS_NULLABLE)
	private Integer topSalesmenHighlightPoints;

	/**
	 * Constructs {@link BCcSalesmanGroupDefinitionEO}
	 */
	public BCcSalesmanGroupDefinitionEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSalesmanGroupDefinitionId();
	}

	/**
	 * @return the salesmanGroupDefinitionId
	 */
	public BCcDataId getSalesmanGroupDefinitionId() {
		return salesmanGroupDefinitionId;
	}

	/**
	 * @return the saleEvaluationGroup
	 */
	public BCcSaleEvaluationGroupEO getSaleEvaluationGroup() {
		return saleEvaluationGroup;
	}

	/**
	 * @param aSaleEvaluationGroup the saleEvaluationGroup to set
	 */
	public void setSaleEvaluationGroup(BCcSaleEvaluationGroupEO aSaleEvaluationGroup) {
		saleEvaluationGroup = aSaleEvaluationGroup;
	}

	/**
	 * @return the salesmanGroupName
	 */
	public String getSalesmanGroupName() {
		return salesmanGroupName;
	}

	/**
	 * @param aSalesmanGroupName the salesmanGroupName to set
	 */
	public void setSalesmanGroupName(String aSalesmanGroupName) {
		salesmanGroupName = aSalesmanGroupName;
	}

	/**
	 * @return the salesmanGroupShortName
	 */
	public String getSalesmanGroupShortName() {
		return salesmanGroupShortName;
	}

	/**
	 * @param aSalesmanGroupShortName the salesmanGroupShortName to set
	 */
	public void setSalesmanGroupShortName(String aSalesmanGroupShortName) {
		salesmanGroupShortName = aSalesmanGroupShortName;
	}

	/**
	 * @return the salesmanType
	 */
	public BCnSalesmanType getSalesmanType() {
		return salesmanType;
	}

	/**
	 * @param aSalesmanType the salesmanType to set
	 */
	public void setSalesmanType(BCnSalesmanType aSalesmanType) {
		salesmanType = aSalesmanType;
	}

	/**
	 * @return the minSalesTarget
	 */
	public Integer getMinSalesTarget() {
		return minSalesTarget;
	}

	/**
	 * @param aMinSalesTarget the minSalesTarget to set
	 */
	public void setMinSalesTarget(Integer aMinSalesTarget) {
		minSalesTarget = aMinSalesTarget;
	}

	/**
	 * @return the maxSalesTarget
	 */
	public Integer getMaxSalesTarget() {
		return maxSalesTarget;
	}

	/**
	 * @param aMaxSalesTarget the maxSalesTarget to set
	 */
	public void setMaxSalesTarget(Integer aMaxSalesTarget) {
		maxSalesTarget = aMaxSalesTarget;
	}

	/**
	 * @return the topSalesmenCount
	 */
	public Integer getTopSalesmenCount() {
		return topSalesmenCount;
	}

	/**
	 * @param aTopSalesmenCount the topSalesmenCount to set
	 */
	public void setTopSalesmenCount(Integer aTopSalesmenCount) {
		topSalesmenCount = aTopSalesmenCount;
	}

	/**
	 * @return the topSalesmenMinPoints
	 */
	public Integer getTopSalesmenMinPoints() {
		return topSalesmenMinPoints;
	}

	/**
	 * @param aTopSalesmenMinPoints the topSalesmenMinPoints to set
	 */
	public void setTopSalesmenMinPoints(Integer aTopSalesmenMinPoints) {
		topSalesmenMinPoints = aTopSalesmenMinPoints;
	}

	/**
	 * @return the topSalesmenHighlightPoints
	 */
	public Integer getTopSalesmenHighlightPoints() {
		return topSalesmenHighlightPoints;
	}

	/**
	 * @param aTopSalesmenHighlightPoints the topSalesmenHighlightPoints to set
	 */
	public void setTopSalesmenHighlightPoints(Integer aTopSalesmenHighlightPoints) {
		topSalesmenHighlightPoints = aTopSalesmenHighlightPoints;
	}

}
