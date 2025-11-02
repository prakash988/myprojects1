package com.bcpraha.prj.sdbp.bl.facade.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.lang.NonNull;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;

/**
 * <p>Title: {@link BCcFacadeApplicationListener}</p>
 * <p>Description: Facade application listener</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 28 $
 * @date 4.9.2013 22:22:31
 */
@Component
public class BCcFacadeApplicationListener implements ApplicationListener<ContextRefreshedEvent> {

	@Autowired
	private BCiDaoManager daoManager;

	@Override
	public void onApplicationEvent(@NonNull ContextRefreshedEvent aEvent) {
		SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);

		daoManager.getSystemDAO().initMetadata();
	}

}
