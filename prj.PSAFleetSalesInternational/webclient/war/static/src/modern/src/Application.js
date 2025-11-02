/**
 * Modern application entry point.
 *
 * @author bretislav.kindl
 * @since 04.08.2022
 */
Ext.define('PSAFS.Application', {
	extend: 'PSAFS.AbstractApplication',

	requires: [
		'EXT.i18n.Localizator', //PDA it must be here
		'PSAFS.component.login.LoginTab',
		'PSAFS.component.main.MainBodyBar',
		'PSAFS.component.main.MainMenuBar',
		'PSAFS.view.financialApproval.FinancialApprovalTab',
		'PSAFS.view.main.Main'
	],

	// defaultToken: SDSC.EnumMetadata.view.ViewType.constants.HOME.routeName,
	//
	// routes: (function () {
	// 	var routes = {},
	// 		action,
	// 		addBase64Route = function (viewType) {
	// 			action = 'on' + SDSC.EnumMetadata.view.ViewType.constants[viewType].viewName;
	//
	// 			routes[SDSC.EnumMetadata.view.ViewType.constants[viewType].routeName] = action;
	// 			routes[SDSC.EnumMetadata.view.ViewType.constants[viewType].routeName + '/:params'] = {
	// 				action: action,
	// 				conditions: { ':params': '((?:[A-Za-z0-9+/]{4})*(?:[A-Za-z0-9+/]{2}==|[A-Za-z0-9+/]{3}=)?)' },
	// 				viewName: SDSC.EnumMetadata.view.ViewType.constants[viewType].viewName
	// 			};
	// 		};
	//
	// 	/**
	// 	 * The routes for each viewType are generated automatically
	// 	 */
	// 	for (var viewType in SDSC.EnumMetadata.view.ViewType.constants) {
	// 		addBase64Route(viewType);
	// 	}
	//
	// 	routes['empty'] = 'onEmpty';
	//
	// 	return routes;
	// })(),

	// launch: function () {
	// 	Ext.USE_NATIVE_JSON = false;
	//
	// 	// Disable the default method override and let the framework decide
	// 	BC.utils.RequestUtils.DEFAULT_METHOD = null;
	//
	// 	Ext.Ajax.on({
	// 		beforerequest: function (_, options) {
	// 			options.params = options.params || {};
	// 			options.params.userContext = BC.userContext;
	// 		}
	// 	});
	//
	//
	// 	/* HPTASK simon.kohout 20.07.2020 14:28 we have to test all requests to BL - this might not be enough... */
	// 	// Ext.Ajax.setDefaultHeaders({
	// 	// 	'X-CSRF-TOKEN': BC.csrf.csrf_token
	// 	// });
	// 	XMLHttpRequest.prototype.origOpen = XMLHttpRequest.prototype.open;
	// 	XMLHttpRequest.prototype.open = function () {
	// 		this.origOpen.apply(this, arguments);
	// 		this.setRequestHeader('X-CSRF-TOKEN', BC.csrf.csrf_token);
	// 	};
	//
	// 	if (typeof BC.needsLogin !== 'undefined' && BC.needsLogin) {
	// 		this.launchLogin();
	// 	}else{
	// 		this.launchMain();
	// 	}
	// },

	/**
	 * @inheritDoc
	 */
	launchMain: function () {
				/**
		 * @type{PSAFS.session.UserSessionInfoOTO} userSessionInfo
		 */
		var userSessionInfo = BC.User;

		Ext.Viewport.add(Ext.create('PSAFS.view.main.Main', { startTabs: BC.startTabs }));
		Ext.Viewport.setMenu(Ext.create('PSAFS.component.main.MainMenuBar'));
		PSAFS.component.main.MainBodyBar.openView({ xtype: 'psafsFinancialApprovalTab' });
	},

	/**
	 * @inheritDoc
	 */
	launchLogin: function (){
		Ext.Viewport.add(Ext.create('PSAFS.view.main.Main'));
		PSAFS.component.main.MainBodyBar.openView({xtype: 'psafsLoginTab'});
	}
});