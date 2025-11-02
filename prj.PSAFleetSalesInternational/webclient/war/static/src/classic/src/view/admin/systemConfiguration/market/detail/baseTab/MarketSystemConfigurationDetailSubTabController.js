/**
 * Market System Configuration Detail - SubTab Controller
 *
 * @author mariia.myhulia
 * @since 24.11.2022
 */
Ext.define('PSAFS.view.admin.systemConfiguration.market.detail.baseTab.MarketSystemConfigurationDetailSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsMarketSystemConfigurationDetailSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.admin.system.MarketSystemConfigurationBaseDataOTOModel',
		'PSAFS.modelGen.admin.system.MarketSystemConfigurationITOModel'
	],

	uses: [
		'BC.i18n'
	],

	onRender: function () {
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {

		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = 'systemConfiguration/getMarketSystemConfigurationBaseData.json',
			params = {
				marketId: vm.get('marketId')
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.system.MarketSystemConfigurationBaseDataOTOModel} */
				const data = result.data;

				if (result.success && data) {
					Ext.suspendLayouts();
					vm.set('marketSystemConfigurationBaseData', data);
					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	customListRenderer: function (value, metadata, record) {
		let res = ''
		if (value) {
			let list = value.map(x => x.text).join(", ");
			res = list
		}
		return res;
	},

	onEdit: function (component, e) {
		this.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCancelEdit: function (component, e) {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			});
	},

	onSave: function (component, e) {
		const me = this,
			v = me.getView();

		const vm = me.getViewModel(),
			params = this.createChangedMarketDataITO(),
			url = 'systemConfiguration/modifyMarketSystemConfiguration.json';

		this.doSave(url, params, vm, v);
	},

	/**
	 * @return {PSAFS.modelGen.admin.system.MarketSystemConfigurationITOModel}
	 */
	createChangedMarketDataITO: function () {
		const vm = this.getViewModel(),
			marketSystemConfigurationBaseData = vm.get('marketSystemConfigurationBaseData');

		/** @type {PSAFS.modelGen.admin.system.MarketSystemConfigurationITOModel} */
		const r = BC.utils.RecordUtils.getByTOMetadata(marketSystemConfigurationBaseData, PSAFS.modelGen.admin.system.MarketSystemConfigurationITOModel.metadata);
		return r;
	},

	doSave: function (url, params, vm, v) {
		const me = this;

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				if (result.success) {
					me.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
					v.fireEvent('datachanged', v);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.Checkbox} cmp
	 * @param {boolean} newValue
	 */
	onProtocolManagementSupportedChanged: function (cmp, newValue) {

		if (!cmp.hasFocus) return;
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),

			params = {
				marketId: vm.get('marketId'),
				isProtocolManagementSupported: newValue,
				isMultiMandantProtocolCreationSupported: vm.get('marketSystemConfigurationBaseData.multiMandantProtocolCreationSupported'),
				isDefaultDiscountGeneratedInProtocolSolicitation: vm.get('marketSystemConfigurationBaseData.defaultDiscountGeneratedInProtocolSolicitation')
			};

		vm.set('marketSystemConfigurationBaseData.protocolManagementSupported', newValue);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'systemConfiguration/validateMarketSystemConfigurationAttributes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.system.MarketSystemConfigurationValidationResultOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('marketSystemConfigurationBaseData.defaultDiscountGeneratedInProtocolSolicitation', data.defaultDiscountGeneratedInProtocolSolicitation)
					vm.set('marketSystemConfigurationBaseData.isDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel', data.isDefaultDiscountGeneratedInProtocolSolicitationFieldPermissionLevel)
					vm.set('marketSystemConfigurationBaseData.isMultiMandantProtocolCreationSupportedFieldPermissionLevel', data.isMultiMandantProtocolCreationSupportedFieldPermissionLevel)
					vm.set('marketSystemConfigurationBaseData.multiMandantProtocolCreationSupported', data.multiMandantProtocolCreationSupported)
				}

			}).always(v.setLoading.bind(v, false))
			.done()

	}


});