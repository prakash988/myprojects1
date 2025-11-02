/**
 * Vb Monitor detail tab controller
 *
 * @author juraj.mosko
 * @since 02.04.2019
 */
Ext.define('HDSM.view.vbmonitor.detail.VbMonitorDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmVbMonitorDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.MessageUtils',
		'HDSM.i18n',
		'HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel',
	],

	uses: [
		'BC.utils.CommonUtils',
		'BC.utils.RequestUtils',
		'BC.utils.BehaviorUtils',
	],

	/**
	 * Add items property id
	 *
	 * @param items [] jahreListe
	 * @returns {*[]}
	 */
	addIdToItems: function (items) {
		const neuJahre = [];
		items.forEach(item => {
			neuJahre.push({ 'id': item });
		});
		return neuJahre;
	},

	onRender: function () {
		const me = this;
		const view = this.getView();
		const vm = this.getViewModel();
		vm.set('planerName', 'vbMonitor');
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'vbMonitor/readSupportedJahre.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const jahreListe = result.data;
				if (result.success && jahreListe) {
					if (jahreListe.length > 0) {
						const result = me.addIdToItems(jahreListe);
						const maxJahr = Math.max(...jahreListe);
						vm.get('jahreStore').setData(result);
						const preselectedJahr = view.getPreselectedJahr();
						vm.set('jahr', preselectedJahr && jahreListe.includes(preselectedJahr) ? preselectedJahr : maxJahr);
						me.onRefresh();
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

	onRefresh: function () {
		const vm = this.getViewModel();
		const view = this.getView();
		/** @type HDSM.planer.PlanerRequestITO */
		const params = {};
		params.idHaendler = vm.get('idHaendler');
		params.jahr = vm.get('jahr');

		BC.utils.RequestUtils.encodeRequestParams(params);
		view.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'vbMonitor/readVbMonitorBasicInfo.json',
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				/** @type {HDSM.vbmonitor.VbMonitorBasicInfoOTO} */
				const data = result.data;
				let currentDetailBody = vm.get('currentDetailBody');
				if (result.success && data) {
					vm.set('headerData', data);
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						if (currentDetailBody) {
							currentDetailBody.hide();
						}
						if (view['getDetail' + vm.get('jahr')]) {
							currentDetailBody = view['getDetail' + vm.get('jahr')]();
							currentDetailBody.show();
						} else if (view['getDetail']) {
							currentDetailBody = view['getDetail']();
							currentDetailBody.show();
						} else {
							BC.utils.MessageUtils.showMsgBox({
								title: BC.i18n.text.common.dlg.warning.TITLE,
								msg: Ext.String.format(HDSM.i18n.text.lw.field.label.KEINE_DATA_JAHR_GEFUNDEN),
								type: BC.utils.MessageUtils.types.WARNING
							});
						}
					});
					vm.set('currentDetailBody', currentDetailBody);
					const metadata = HDSM.modelGen.haendler.HaendlerBasicInfoOTOModel.metadata;
					const jvzModificationPermissionLevel = metadata.jvzEinstufungModificationPermissionLevel.name;
					const jvzEinstufungHistoryViewPermissionLevel = metadata.jvzEinstufungHistoryViewPermissionLevel.name;
					vm.set(jvzModificationPermissionLevel, data.haendlerBasicInfo.jvzModificationPermissionLevel);
					vm.set(jvzEinstufungHistoryViewPermissionLevel, data.haendlerBasicInfo.jvzEinstufungHistoryViewPermissionLevel);
					if (currentDetailBody) {
						currentDetailBody.fireEvent('refresh');
					}
				}
				view.setLoading(false);
			})
			.done();
	},

	onClickHistorie: (component) => {
		const view = component.lookupViewModel().getView();
		view.getPlanerJvzEinstufungHistorieDialog().show();
	},

	onClickJVZ: (component) => {
		const view = component.lookupViewModel().getView();
		view.getPlanerJvzEinstufungDialog().show();
	},

	// onClickAusnahmegenehmigung: (component) => {
	// 	const mode = BC.utils.BehaviorUtils.modes.create;
	// 	const vm = component.lookupViewModel();
	// 	const view = vm.getView();
	// 	vm.set('ausnahmegenehmigungMode', mode);
	// 	view.getPlanerAusnahmegenehmigungDialog().show();
	// }
});