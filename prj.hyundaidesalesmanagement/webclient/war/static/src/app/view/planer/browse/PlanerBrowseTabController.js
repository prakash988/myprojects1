/**
 * planer browse tab controller
 *
 * @author vladislav.kostka
 * @since 29.01.2019
 * @abstract
 */
Ext.define('HDSM.view.planer.browse.PlanerBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmPlanerBrowseTabController',

	requires: [
		'BC.i18n',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'HDSM.i18n'
	],

	onRefresh: function () {
		this.getViewModel().get('gridStore').reload();
	},

	onResponseData: function (store, result) {
	},

	onRender: function() {
		const me = this;
		const view = this.getView();
		const vm = this.getViewModel();
		const planerName = me.getViewModel().get('planerName');
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: `${planerName}/readSupportedJahreOfReport.json`,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const jahreListe = result.data;
				if (result.success && jahreListe) {
					if (jahreListe.length > 0) {
						me.initReportButtonMenuItems(jahreListe);
					} else {
						BC.utils.MessageUtils.showMsgBox({
							title: BC.i18n.text.common.dlg.warning.TITLE,
							msg: Ext.String.format(HDSM.i18n.text.lw.field.label.JAHRE_NICHT_UNTERSTUETZT),
							type: BC.utils.MessageUtils.types.WARNING
						});
					}
				}
				view.setLoading(false);
			})
			.done();

		BC.utils.RequestUtils
			.ajax({
				url: `${planerName}/readSupportedJahreOfJahresReport.json`,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const jahreListe = result.data;
				if (result.success && jahreListe) {
					if (jahreListe.length > 0) {
						me.initReportJahresButtonMenuItems(jahreListe);
					} else {
						BC.utils.MessageUtils.showMsgBox({
							title: BC.i18n.text.common.dlg.warning.TITLE,
							msg: Ext.String.format(HDSM.i18n.text.lw.field.label.JAHRE_NICHT_UNTERSTUETZT),
							type: BC.utils.MessageUtils.types.WARNING
						});
					}
				}
				view.setLoading(false);
			})
			.done();
	},

	initReportButtonMenuItems(result) {
		const me = this;
		const reportButton = this.lookupReference('reportButton');
		if (reportButton && result) {
			const menu = reportButton.menu;

			if (menu.items.length > 0) {
				// remove previous items
				menu.removeAll();
			}
			result.forEach((record) => {
				// add new items
				menu.add({
					config: {
						storeData: record,
					},
					text: record,
					handler: function (menuItem) {
						me.onReport(menuItem.config.storeData);
					}
				})
			});
		}
	},

	initReportJahresButtonMenuItems(result) {
		const me = this;
		const reportButton = this.lookupReference('reportJahresButton');
		if (reportButton && result) {
			const menu = reportButton.menu;

			if (menu.items.length > 0) {
				// remove previous items
				menu.removeAll();
			}
			result.forEach((record) => {
				// add new items
				menu.add({
					config: {
						storeData: record,
					},
					text: record,
					handler: function (menuItem) {
						me.onJahresReport(menuItem.config.storeData);
					}
				})
			});
		}
	},

	onOpenDetail: function () {
		const me = this;
		const currentRecord = me.getViewModel().get('currentRecord');
		const planerType = me.getView().getPlanerType();
		HDSM.view.main.MainTabPanel.openTab(Ext.apply({
			viewModel: {
				data: {
					idHaendler: currentRecord.getId()
				}
			},
			planerType: planerType
		}, me.getView().getDetailTabConfig()));
	},

	onReport: function (jahr) {
		const vm = this.getViewModel();
		const planerName = vm.get('planerName');
		const reportConfirmMessageLabel = vm.get('reportConfirmMessageLabel');

		const params = {};
		params.jahr = jahr;
		BC.utils.RequestUtils.encodeRequestParams(params);

		const grid = this.getView().lookupReference('PlanerBrowseGrid');
		const loadMask = grid.getView().loadMask;
		const renderTarget = loadMask && loadMask.target && loadMask.target.getEl() || grid.getEl();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, reportConfirmMessageLabel,
			function (choice) {
				if (choice === 'yes') {
					const requestConfig = {};
					BC.utils.ResourceUtils.generateAndDownloadDocument({
						renderTo: renderTarget,
						tContext: vm.get('tContext'),
						requestConfig: Ext.Object.merge({
							url: `${planerName}/readPlanerBrowseReport.json`,
							params: params,
							method: 'GET'
						}, requestConfig)
					}, true);
				}
			}
		);
	},

	onJahresReport: function (jahr) {
		const vm = this.getViewModel();
		const planerName = vm.get('planerName');
		const reportConfirmMessageLabel = vm.get('reportJahresConfirmMessageLabel');

		const params = {};
		params.jahr = jahr;
		BC.utils.RequestUtils.encodeRequestParams(params);

		const grid = this.getView().lookupReference('PlanerBrowseGrid');
		const loadMask = grid.getView().loadMask;
		const renderTarget = loadMask && loadMask.target && loadMask.target.getEl() || grid.getEl();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, reportConfirmMessageLabel,
			function (choice) {
				if (choice === 'yes') {
					const requestConfig = {};
					BC.utils.ResourceUtils.generateAndDownloadDocument({
						renderTo: renderTarget,
						tContext: vm.get('tContext'),
						requestConfig: Ext.Object.merge({
							url: `${planerName}/readPlanerJahresBrowseReport.json`,
							params: params,
							method: 'GET'
						}, requestConfig)
					}, true);
				}
			}
		);
	}
});