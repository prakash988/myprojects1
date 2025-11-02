package com.bcpraha.prj.psafs.bl.facade.common;

import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

/**
 * <p>Title: {@link BCcFacadeApplicationListener}</p>
 * <p>Description: Facade application listener</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 4.9.2013 22:22:31
 */
@Component
public class BCcFacadeApplicationListener implements ApplicationListener<ContextRefreshedEvent> {

	@Override
	public void onApplicationEvent(@NonNull ContextRefreshedEvent aEvent) {
		// This should no longer be needed. The DelegatingSecurityContextAsyncTaskExecutor is now used as async task executor
		//SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
	}

}
