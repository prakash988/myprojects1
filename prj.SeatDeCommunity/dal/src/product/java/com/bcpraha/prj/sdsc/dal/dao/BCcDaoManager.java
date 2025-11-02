package com.bcpraha.prj.sdsc.dal.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdsc.dal.dao.community.BCiCommunityDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.activity.BCiActivityDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.article.BCiArticleDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.forum.BCiForumDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.gallery.BCiGalleryDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.highlight.BCiHighlightDAO;
import com.bcpraha.prj.sdsc.dal.dao.community.member.BCiMemberDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiLotteryDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSlotMachineDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.lottery.BCiSpinningWheelDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.trophy.BCiTrophyDAO;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.sdsc.dal.dao.participation.BCiParticipationDAO;
import com.bcpraha.prj.sdsc.dal.dao.prize.BCiPrizeDAO;
import com.bcpraha.prj.sdsc.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;

/**
 * <p>
 * Title: {@link BCcDaoManager}
 * </p>
 * <p>
 * Description: DAO manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 20:27:47
 */
@Service
public class BCcDaoManager implements BCiDaoManager {

	@Autowired
	private BCiSystemDAO systemDAO;

	@Autowired
	private BCiResourceDAO resourceDAO;

	@Autowired
	private BCiDealerDAO dealerDAO;

	@Autowired
	private BCiSalesmanDAO salesmanDAO;

	@Autowired
	private BCiParticipationDAO participationDAO;

	@Autowired
	private BCiCommunityDAO communityDAO;

	@Autowired
	private BCiHighlightDAO highlightDAO;

	@Autowired
	private BCiMemberDAO memberDAO;

	@Autowired
	private BCiArticleDAO articleDAO;

	@Autowired
	private BCiForumDAO forumDAO;

	@Autowired
	private BCiActivityDAO activityDAO;

	@Autowired
	private BCiPrizeDAO prizeDAO;

	@Autowired
	private BCiSaleRegistrationDAO saleRegistrationDAO;

	@Autowired
	private BCiCompetitionDAO competitionDAO;

	@Autowired
	private BCiSalesCompetitionDAO salesCompetitionDAO;

	@Autowired
	private BCiTrophyDAO trophyDAO;

	@Autowired
	private BCiLotteryDAO lotteryDAO;

	@Autowired
	private BCiSlotMachineDAO slotMachineDAO;

	@Autowired
	private BCiSpinningWheelDAO spinningWheelDAO;

	@Autowired
	private BCiGalleryDAO galleryDAO;

	/**
	 * Constructs {@link BCcDaoManager}
	 */
	public BCcDaoManager() {
		super();
	}

	@Override
	public BCiSystemDAO getSystemDAO() {
		return systemDAO;
	}

	@Override
	public BCiResourceDAO getResourceDAO() {
		return resourceDAO;
	}

	@Override
	public BCiDealerDAO getDealerDAO() {
		return dealerDAO;
	}

	@Override
	public BCiSalesmanDAO getSalesmanDAO() {
		return salesmanDAO;
	}

	@Override
	public BCiParticipationDAO getParticipationDAO() {
		return participationDAO;
	}

	@Override
	public BCiCommunityDAO getCommunityDAO() {
		return communityDAO;
	}

	@Override
	public BCiHighlightDAO getHighlightDAO() {
		return highlightDAO;
	}

	@Override
	public BCiMemberDAO getMemberDAO() {
		return memberDAO;
	}

	@Override
	public BCiArticleDAO getArticleDAO() {
		return articleDAO;
	}

	@Override
	public BCiForumDAO getForumDAO() {
		return forumDAO;
	}

	@Override
	public BCiActivityDAO getActivityDAO() {
		return activityDAO;
	}

	@Override
	public BCiPrizeDAO getPrizeDAO() {
		return prizeDAO;
	}

	@Override
	public BCiSaleRegistrationDAO getSaleRegistrationDAO() {
		return saleRegistrationDAO;
	}

	@Override
	public BCiCompetitionDAO getCompetitionDAO() {
		return competitionDAO;
	}

	@Override
	public BCiSalesCompetitionDAO getSalesCompetitionDAO() {
		return salesCompetitionDAO;
	}

	@Override
	public BCiTrophyDAO getTrophyDAO() {
		return trophyDAO;
	}

	@Override
	public BCiLotteryDAO getLotteryDAO() {
		return lotteryDAO;
	}

	@Override
	public BCiSlotMachineDAO getSlotMachineDAO() {
		return slotMachineDAO;
	}

	@Override
	public BCiSpinningWheelDAO getSpinningWheelDAO() {
		return spinningWheelDAO;
	}

	@Override
	public BCiGalleryDAO getGalleryDAO() {
		return galleryDAO;
	}
}
