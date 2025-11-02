package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryPrizeEO}
 * </p>
 * <p>
 * Description: Lottery prize EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 10.9.2012 14:00:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryPrizeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.LOTTERY_PRIZE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.LOTTERY_PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.LOTTERY_PRIZE_ID_NULLABLE, unique = true)
	private BCcDataId lotteryPrizeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	private BCcLotteryPrizeCategoryEO lotteryPrizeCategory;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_NAME_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_NAME_LENGTH)
	private String prizeName;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_CODE_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_CODE_LENGTH)
	private String prizeCode;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_DESCRIPTION_NULLABLE)
	private String prizeDescription;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_IMAGE_ID_NULLABLE)
	private BCcImageEO prizeImage;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.WON_PRIZE_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.WON_PRIZE_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.WON_PRIZE_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.WON_PRIZE_IMAGE_ID_NULLABLE)
	private BCcImageEO wonPrizeImage;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.PRIZE_COUNT_NULLABLE)
	private Integer prizeCount;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.SALESMAN_POSSIBLE_WINS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.SALESMAN_POSSIBLE_WINS_NULLABLE)
	private Integer salesmanPossibleWins;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.VISIBLE_NULLABLE)
	private boolean visible;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_PRIZE_PARAMETER_DEFINITION_EO.LOTTERY_PRIZE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.LOTTERY_PRIZE_PARAMETER_DEFINITION_EO.SORT_ORDER)
	private final Collection<BCcLotteryPrizeParameterDefinitionEO> lotteryPrizeParameterDefinitionCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcLotteryPrizeEO}
	 */
	public BCcLotteryPrizeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getLotteryPrizeId();
	}

	/**
	 * @return the lotteryPrizeId
	 */
	public BCcDataId getLotteryPrizeId() {
		return lotteryPrizeId;
	}

	/**
	 * @return the lotteryPrizeCategory
	 */
	public BCcLotteryPrizeCategoryEO getLotteryPrizeCategory() {
		return lotteryPrizeCategory;
	}

	/**
	 * @param aLotteryPrizeCategory the lotteryPrizeCategory to set
	 */
	public void setLotteryPrizeCategory(BCcLotteryPrizeCategoryEO aLotteryPrizeCategory) {
		lotteryPrizeCategory = aLotteryPrizeCategory;
	}

	/**
	 * @return the prizeName
	 */
	public String getPrizeName() {
		return prizeName;
	}

	/**
	 * @param aPrizeName the prizeName to set
	 */
	public void setPrizeName(String aPrizeName) {
		prizeName = aPrizeName;
	}

	/**
	 * @return the prizeCode
	 */
	public String getPrizeCode() {
		return prizeCode;
	}

	/**
	 * @param aPrizeCode the prizeCode to set
	 */
	public void setPrizeCode(String aPrizeCode) {
		prizeCode = aPrizeCode;
	}

	/**
	 * @return the prizeDescription
	 */
	public String getPrizeDescription() {
		return prizeDescription;
	}

	/**
	 * @param aPrizeDescription the prizeDescription to set
	 */
	public void setPrizeDescription(String aPrizeDescription) {
		prizeDescription = aPrizeDescription;
	}

	/**
	 * Getter for property 'prizeImage'.
	 *
	 * @return Value for property 'prizeImage'.
	 */
	public BCcImageEO getPrizeImage() {
		return prizeImage;
	}

	/**
	 * Setter for property 'prizeImage'.
	 *
	 * @param aPrizeImage Value to set for property 'prizeImage'.
	 */
	public void setPrizeImage(BCcImageEO aPrizeImage) {
		prizeImage = aPrizeImage;
	}

	/**
	 * @return the wonPrizeImage
	 */
	public BCcImageEO getWonPrizeImage() {
		return wonPrizeImage;
	}

	/**
	 * @param aWonPrizeImage the wonPrizeImage to set
	 */
	public void setWonPrizeImage(BCcImageEO aWonPrizeImage) {
		wonPrizeImage = aWonPrizeImage;
	}

	/**
	 * @return the prizeCount
	 */
	public Integer getPrizeCount() {
		return prizeCount;
	}

	/**
	 * @param aPrizeCount the prizeCount to set
	 */
	public void setPrizeCount(Integer aPrizeCount) {
		prizeCount = aPrizeCount;
	}

	/**
	 * @return the salesmanPossibleWins
	 */
	public Integer getSalesmanPossibleWins() {
		return salesmanPossibleWins;
	}

	/**
	 * @param aSalesmanPossibleWins the salesmanPossibleWins to set
	 */
	public void setSalesmanPossibleWins(Integer aSalesmanPossibleWins) {
		salesmanPossibleWins = aSalesmanPossibleWins;
	}

	/**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @param aVisible the visible to set
	 */
	public void setVisible(boolean aVisible) {
		visible = aVisible;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the lottery prize parameter definition collection
	 */
	public Collection<BCcLotteryPrizeParameterDefinitionEO> getLotteryPrizeParameterDefinitionCollection() {
		return lotteryPrizeParameterDefinitionCollection;
	}
}
