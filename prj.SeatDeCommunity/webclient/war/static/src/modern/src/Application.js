/**
 * Modern application entry point.
 *
 * @author petr.darbujan
 * @since 12.11.2018
 */
Ext.define('SDSC.Application', {
	extend: 'SDSC.AbstractApplication',

	requires: [
		'BC.component.MessageBox',
		'SDSC.EnumMetadata',
		'SDSC.community.view.*',
		'SDSC.community.widgets.*',
		'SDSC.view.login.Login',
		'SDSC.view.main.Main',
		'SDSC.view.main.Maintenance',
		'SDSC.view.systemMessage.SYSMSG20Dialog'
		//, 'SDSC.testMain.TestModernMain'
	],

	launchLogin: function () {
		var dlg = this.viewport.add({ xtype: 'sdscLogin' });
		dlg.show();
	},

	defaultToken: SDSC.EnumMetadata.view.ViewType.constants.HOME.routeName,

	routes: (function () {
		var routes = {},
			action,
			addBase64Route = function (viewType) {
				action = 'on' + SDSC.EnumMetadata.view.ViewType.constants[viewType].viewName;

				routes[SDSC.EnumMetadata.view.ViewType.constants[viewType].routeName] = action;
				routes[SDSC.EnumMetadata.view.ViewType.constants[viewType].routeName + '/:params'] = {
					action: action,
					conditions: { ':params': '((?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?)' },
					viewName: SDSC.EnumMetadata.view.ViewType.constants[viewType].viewName
				};
			};

		/**
		 * The routes for each viewType are generated automatically
		 */
		for (var viewType in SDSC.EnumMetadata.view.ViewType.constants) {
			addBase64Route(viewType);
		}

		routes['empty'] = 'onEmpty';

		return routes;
	})(),

	/**
	 * The updateRoutes function checks the route's integrity: Whether exist its view-class. Whether exist its action-handler (function in this controller)
	 * @param routes
	 */
	updateRoutes: function (routes) {
		var cls, action, routeExist;

		for (var routeName in routes) {
			cls = null;
			routeExist = false;
			if (routeName.indexOf('/:params') > 0) {
				continue;
			}
			for (var viewType in SDSC.EnumMetadata.view.ViewType.constants) {
				if (SDSC.EnumMetadata.view.ViewType.constants[viewType].routeName === routeName) {
					routeExist = true;
					cls = Ext.ClassManager.getNameByAlias('widget.sdsc' + SDSC.EnumMetadata.view.ViewType.constants[viewType].viewName);
					if (!cls) {
						Ext.log('MainController: Missing view-class : sdsc' + SDSC.EnumMetadata.view.ViewType.constants[viewType].viewName + '  for viewType: ' + viewType);
					}
					action = routes[routeName].action;
					if (!Ext.isFunction(this[action])) {
						Ext.log('MainController: Missing function : ' + action + '  for route name: ' + routeName + '  viewType: ' + viewType);
					}
					break;
				}
			}
			if (!routeExist) {
				Ext.log('MainController: Missing viewType configuration for route: ' + routeName);
			}
		}

		for (var widgetType in SDSC.EnumMetadata.view.WidgetType.constants) {
			cls = Ext.ClassManager.getNameByAlias('widget.sdsc' + SDSC.EnumMetadata.view.WidgetType.constants[widgetType].widgetName);
			if (!cls) {
				Ext.log('MainController: Missing widget-class : sdsc' + SDSC.EnumMetadata.view.WidgetType.constants[widgetType].widgetName + '  for widgetName: ' + widgetType);
			}
		}
	},

	onHomeView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.HOME, params);
	},

	onMemberView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.MEMBER, params);
	},

	onMemberListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.MEMBER_LIST, params);
	},

	onForumListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.FORUM_LIST, params);
	},

	onForumView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.FORUM, params);
	},

	onForumCategoryView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.FORUM_CATEGORY, params);
	},

	onSearchResultView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.SEARCH_RESULT, params);
	},

	onCompetitionIntroductionView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_INTRODUCTION, params);
	},

	onForumTopicView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.FORUM_TOPIC, params);
	},

	onCompetitionRankingListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_RANKING_LIST, params);
	},

	onCompetitionSalesRatingView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_SALES_RATING, params);
	},

	onSaleRegistrationListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST, params);
	},

	onCompetitionSaleRegistrationListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_SALE_REGISTRATION_LIST, params);
	},

	onSalesRatingView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.SALES_RATING, params);
	},

	onCompetitionInformationView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.COMPETITION_INFORMATION, params);
	},

	onSalesmanPrizeView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.SALESMAN_PRIZE, params);
	},

	onParticipationView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.PARTICIPATION, params);
	},

	onHighlightListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.HIGHLIGHT_LIST, params);
	},

	onUserListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.USER_LIST, params);
	},

	onUserAccountGroupListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.USER_ACCOUNT_GROUP_LIST, params);
	},

	onCommunityNotificationMailingListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.COMMUNITY_NOTIFICATION_MAILING_LIST, params);
	},

	onQuartzJobListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.QUARTZ_JOB_LIST, params);
	},

	onGalleryListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.GALLERY_LIST, params);
	},

	onGalleryView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.GALLERY, params);
	},

	onPrizeListView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.PRIZE_LIST, params);
	},

	onTrophiesView: function (params) {
		SDSC.MainBodyBar.activateView(SDSC.EnumMetadata.view.ViewType.constants.TROPHIES, params);
	},

	onEmpty: function () {
	},

	listen: {
		controller: {
			'#': {
				unmatchedroute: 'onUnmatchedRoute'
			}
		}
	},

	onUnmatchedRoute: function (hash) {
		console.log('onUnmatchedRoute detected ', hash);
	},

	/**
	 *
	 * @param {SDSC.session.UserSessionInfoOTO} userSessionInfo
	 */
	launchMain: function (userSessionInfo) {

		var memberId = userSessionInfo.userId;


		if (userSessionInfo.maintenanceInfo && userSessionInfo.maintenanceInfo.maintenanceActive) {
			this.viewport.add({
				xtype: 'sdscMaintenance',
				viewModel: {
					data: {
						maintenanceInfo: userSessionInfo.maintenanceInfo
					}
				}
			});
			return;
		}

		if (userSessionInfo.systemMessage) {
			var dlg = this.viewport.add({
				xtype: 'sdsc' + userSessionInfo.systemMessage.systemMessageCode + 'Dialog',
				systemMessageId: userSessionInfo.systemMessage.systemMessageId,
				memberId: memberId,
				viewModel: {
					data: {
						systemMessageId: userSessionInfo.systemMessage.systemMessageId
					}
				}
			});

			dlg.show()
		}
		if (BC.buildProfile === 'testModern') {
			throw 'Unsupported profile'
			// this.viewport.add({
			// 	xtype: 'sdscTestMain'
			// })
		} else {
			this.viewport.add({
				xtype: 'sdscMain',
				viewModel: { data: { userSessionInfo: userSessionInfo } }
			});
		}


		// var applicationModule = userSessionInfo.applicationModule,
		// 	cApplicationModule = SDSC.EnumMetadata.system.ApplicationModule.constants;
		//
		// if (applicationModule === cApplicationModule.COMMUNITY.name) {
		// 	Ext.create('SDSC.view.main.Main', { viewModel: { data: { userSessionInfo: userSessionInfo } } });
		// 	/* HPTASK simon.kohout 01.08.2017 10:12 Create new module for slot machine? */
		// } else if (applicationModule === cApplicationModule.SALESMAN.name) {
		// 	Ext.create('SDSC.view.slotmachine.main.SlotMachineMain', { viewModel: { data: { userSessionInfo: userSessionInfo } } });
		// } else {
		// 	throw 'Unsupported application module [' + applicationModule + '] !';
		// }
	}
});