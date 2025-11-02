package com.bcpraha.prj.sdsc.dal.dao;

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
 * Title: {@link BCiDaoManager}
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
 * @date 1.2.2013 20:27:24
 */
public interface BCiDaoManager {

	/**
	 * Gets system DAO
	 *
	 * @return system DAO
	 */
	BCiSystemDAO getSystemDAO();

	/**
	 * Gets resource DAO
	 *
	 * @return resource DAO
	 */
	BCiResourceDAO getResourceDAO();

	/**
	 * @return dealer DAO
	 */
	BCiDealerDAO getDealerDAO();

	/**
	 * @return salesman DAO
	 */
	BCiSalesmanDAO getSalesmanDAO();

	/**
	 * @return participation DAO
	 */
	BCiParticipationDAO getParticipationDAO();

	/**
	 * @return community DAO
	 */
	BCiCommunityDAO getCommunityDAO();

	/**
	 * @return highlight DAO
	 */
	BCiHighlightDAO getHighlightDAO();

	/**
	 * @return member DAO
	 */
	BCiMemberDAO getMemberDAO();

	/**
	 * @return article DAO
	 */
	BCiArticleDAO getArticleDAO();

	/**
	 * @return forum DAO
	 */
	BCiForumDAO getForumDAO();

	/**
	 * @return activity DAO
	 */
	BCiActivityDAO getActivityDAO();

	/**
	 * @return the prize DAO
	 */
	BCiPrizeDAO getPrizeDAO();

	/**
	 * @return sale registration DAO
	 */
	BCiSaleRegistrationDAO getSaleRegistrationDAO();

	/**
	 * @return salesman competition DAO
	 */
	BCiCompetitionDAO getCompetitionDAO();

	/**
	 * @return sales competition DAO
	 */
	BCiSalesCompetitionDAO getSalesCompetitionDAO();

	/**
	 * Getter for property 'trophyDAO'.
	 *
	 * @return Value for property 'trophyDAO'.
	 */
	BCiTrophyDAO getTrophyDAO();

	/**
	 * Getter for property 'lotteryDAO'.
	 *
	 * @return Value for property 'lotteryDAO'.
	 */
	BCiLotteryDAO getLotteryDAO();

	/**
	 * Getter for property 'slotMachineDAO'.
	 *
	 * @return Value for property 'slotMachineDAO'.
	 */
	BCiSlotMachineDAO getSlotMachineDAO();

	/**
	 * Getter for property 'spinningWheelDAO'.
	 *
	 * @return Value for property 'spinningWheelDAO'.
	 */
	BCiSpinningWheelDAO getSpinningWheelDAO();

	/**
	 * Getter for property 'galleryDAO'.
	 *
	 * @return Value for property 'galleryDAO'.
	 */
	BCiGalleryDAO getGalleryDAO();

}