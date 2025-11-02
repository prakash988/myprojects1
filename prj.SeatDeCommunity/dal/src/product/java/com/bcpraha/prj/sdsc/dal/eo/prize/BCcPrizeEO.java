package com.bcpraha.prj.sdsc.dal.eo.prize;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcPrizeStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryDrawEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophyEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcPrizeEO}</p>
 * <p>Description: The prizeDefinition winner EO</p>
 * <p>Copyright: Copyright (c) 2019 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 13.5.2019 9:38:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_PRIZE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_PRIZE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_PRIZE_ENTITY.SEQUENCE_NAME)
})
public class BCcPrizeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_PRIZE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_NULLABLE, unique = true)
	private BCcDataId prizeId;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_DEFINITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_DEFINITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_DEFINITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_DEFINITION_ID_NULLABLE)
	private BCcPrizeDefinitionEO prizeDefinition;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.SALESMAN_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.WON_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.WON_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.WON_AT_NULLABLE)
	private Date wonAt;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_STATE_NULLABLE)
	@Type(type = BCcPrizeStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_STATE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_STATE_NULLABLE)
	private BCnPrizeState prizeState;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_COUNT_NULLABLE)
	private Integer prizeCount;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_AVAILABLE_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_AVAILABLE_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_AVAILABLE_AT_NULLABLE)
	private Date prizeAvailableAt;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.ACCEPTED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_ENTITY.ACCEPTED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_ENTITY.ACCEPTED_BY_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.ACCEPTED_BY_NULLABLE)
	private BCcUserEO acceptedBy;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.ACCEPTED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.ACCEPTED_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.ACCEPTED_AT_NULLABLE)
	private Date acceptedAt;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.REFUSAL_DEADLINE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSAL_DEADLINE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSAL_DEADLINE_NULLABLE)
	private Date refusalDeadline;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_BY_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_BY_NULLABLE)
	private BCcUserEO refusedBy;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_AT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_AT_NULLABLE)
	private Date refusedAt;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_PRIZE_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_PRIZE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.REFUSED_PRIZE_COUNT_NULLABLE)
	private Integer refusedPrizeCount;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.IS_TAX_PAID_BY_SEAT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.IS_TAX_PAID_BY_SEAT_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.IS_TAX_PAID_BY_SEAT_NULLABLE)
	private boolean isTaxPaidBySeat;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.ORIGINAL_PRIZE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_ENTITY.ORIGINAL_PRIZE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_ENTITY.ORIGINAL_PRIZE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.ORIGINAL_PRIZE_ID_NULLABLE)
	private BCcPrizeEO originalPrize;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.LOTTERY_DRAW_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_ENTITY.LOTTERY_DRAW_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_ENTITY.LOTTERY_DRAW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.LOTTERY_DRAW_ID_NULLABLE)
	private BCcLotteryDrawEO lotteryDraw;

	@Nullable(BCcgMetadata.DSC_PRIZE_ENTITY.TROPHY_EVALUATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_PRIZE_ENTITY.TROPHY_EVALUATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_PRIZE_ENTITY.TROPHY_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_PRIZE_ENTITY.TROPHY_EVALUATION_ID_NULLABLE)
	private BCcTrophyEvaluationEO trophyEvaluation;

	@OneToMany(mappedBy = BCcgEntityMetadata.PRIZE_DOCUMENT_EO.PRIZE, fetch = FetchType.LAZY)
	private final Collection<BCcPrizeDocumentEO> prizeDocumentCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PRIZE_NOTIFICATION_EO.PRIZE, fetch = FetchType.LAZY)
	private final Collection<BCcPrizeNotificationEO> prizeNotificationCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcPrizeEO}
	 */
	public BCcPrizeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getPrizeId();
	}

	/**
	 * @return the prizeId
	 */
	public BCcDataId getPrizeId() {
		return prizeId;
	}

	/**
	 * @return the club prizeDefinition
	 */
	public BCcPrizeDefinitionEO getPrizeDefinition() {
		return prizeDefinition;
	}

	/**
	 * @param aClubPrize the club prizeDefinition
	 */
	public void setPrizeDefinition(BCcPrizeDefinitionEO aClubPrize) {
		prizeDefinition = aClubPrize;
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * @return the wonAt
	 */
	public Date getWonAt() {
		return wonAt;
	}

	/**
	 * @param aWonAt the wonAt
	 */
	public void setWonAt(Date aWonAt) {
		wonAt = aWonAt;
	}

	/**
	 * @return the prizeState
	 */
	public BCnPrizeState getPrizeState() {
		return prizeState;
	}

	/**
	 * @param aPrizeState the prizeState
	 */
	public void setPrizeState(BCnPrizeState aPrizeState) {
		prizeState = aPrizeState;
	}

	/**
	 * @return the prizeCount
	 */
	public Integer getPrizeCount() {
		return prizeCount;
	}

	/**
	 * @param aPrizeCount the prizeCount
	 */
	public void setPrizeCount(Integer aPrizeCount) {
		prizeCount = aPrizeCount;
	}

	/**
	 * Gets prizeAvailableAt
	 *
	 * @return prizeAvailableAt
	 */
	public Date getPrizeAvailableAt() {
		return prizeAvailableAt;
	}

	/**
	 * Sets prizeAvailableAt
	 *
	 * @param aPrizeAvailableAt prizeAvailableAt
	 */
	public void setPrizeAvailableAt(Date aPrizeAvailableAt) {
		prizeAvailableAt = aPrizeAvailableAt;
	}

	/**
	 * @return the acceptedBy
	 */
	public BCcUserEO getAcceptedBy() {
		return acceptedBy;
	}

	/**
	 * @param aAcceptedBy the acceptedBy
	 */
	public void setAcceptedBy(BCcUserEO aAcceptedBy) {
		acceptedBy = aAcceptedBy;
	}

	/**
	 * @return the acceptedAt
	 */
	public Date getAcceptedAt() {
		return acceptedAt;
	}

	/**
	 * @param aAcceptedAt the acceptedAt
	 */
	public void setAcceptedAt(Date aAcceptedAt) {
		acceptedAt = aAcceptedAt;
	}

	/**
	 * @return the refusalDeadline
	 */
	public Date getRefusalDeadline() {
		return refusalDeadline;
	}

	/**
	 * @param aRefusalDeadline the refusalDeadline
	 */
	public void setRefusalDeadline(Date aRefusalDeadline) {
		refusalDeadline = aRefusalDeadline;
	}

	/**
	 * @return the refusedBy
	 */
	public BCcUserEO getRefusedBy() {
		return refusedBy;
	}

	/**
	 * @param aRefusedBy the refusedBy
	 */
	public void setRefusedBy(BCcUserEO aRefusedBy) {
		refusedBy = aRefusedBy;
	}

	/**
	 * @return the refusedAt
	 */
	public Date getRefusedAt() {
		return refusedAt;
	}

	/**
	 * @param aRefusedAt the refusedAt
	 */
	public void setRefusedAt(Date aRefusedAt) {
		refusedAt = aRefusedAt;
	}

	/**
	 * @return the refusedPrizeCount
	 */
	public Integer getRefusedPrizeCount() {
		return refusedPrizeCount;
	}

	/**
	 * @param aRefusedPrizeCount the refusedPrizeCount
	 */
	public void setRefusedPrizeCount(Integer aRefusedPrizeCount) {
		refusedPrizeCount = aRefusedPrizeCount;
	}

	/**
	 * @return the taxPaidBySeat
	 */
	public boolean isTaxPaidBySeat() {
		return isTaxPaidBySeat;
	}

	/**
	 * @param aTaxPaidBySeat the taxPaidBySeat
	 */
	public void setTaxPaidBySeat(boolean aTaxPaidBySeat) {
		isTaxPaidBySeat = aTaxPaidBySeat;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	/**
	 * @return the originalPrize
	 */
	public BCcPrizeEO getOriginalPrize() {
		return originalPrize;
	}

	/**
	 * @param aOriginalPrize the originalPrize
	 */
	public void setOriginalPrize(BCcPrizeEO aOriginalPrize) {
		originalPrize = aOriginalPrize;
	}

	/**
	 * @return the lotteryDraw
	 */
	public BCcLotteryDrawEO getLotteryDraw() {
		return lotteryDraw;
	}

	/**
	 * @param aLotteryDraw the lotteryDraw
	 */
	public void setLotteryDraw(BCcLotteryDrawEO aLotteryDraw) {
		lotteryDraw = aLotteryDraw;
	}

	/**
	 * @return the trophyEvaluation
	 */
	public BCcTrophyEvaluationEO getTrophyEvaluation() {
		return trophyEvaluation;
	}

	/**
	 * @param aTrophyEvaluation the trophyEvaluation
	 */
	public void setTrophyEvaluation(BCcTrophyEvaluationEO aTrophyEvaluation) {
		trophyEvaluation = aTrophyEvaluation;
	}

	/**
	 * @return teh prize do
	 */
	public Collection<BCcPrizeDocumentEO> getPrizeDocumentCollection() {
		return prizeDocumentCollection;
	}

	/**
	 * @return the prizeNotificationCollection
	 */
	public Collection<BCcPrizeNotificationEO> getPrizeNotificationCollection() {
		return prizeNotificationCollection;
	}
}
