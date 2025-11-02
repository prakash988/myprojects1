/**
 * Protocol Request - Protocol Data - SubTab Controller
 *
 * @author petr.darbujan
 * @since 14.11.2022
 */
Ext.define('PSAFS.view.protocol.detail.request.subTabs.protocolData.ProtocolRequestProtocolDataSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolRequestProtocolDataSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils'
	],

	uses: [
		'BC.utils.RecordUtils',
		'PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridController',
		'PSAFS.modelGen.protocol.request.ProtocolRequestProtocolITOModel'
	],

	onRefresh: function () {
		const vm = this.getViewModel(),
			me = this,
			view = me.getView(),
			params = {
				protocolRequestId: vm.get('protocolRequestId')
			};

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/readProtocolRequestProtocolData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.request.ProtocolRequestProtocolDataOTO} */
				const data = result.data;

				if (result.success && data) {
					vm.set('protocolData', data);
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},

	onEdit: function () {
		this.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			});
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onSave: function (component, e) {
		const me = this,
			v = me.getView();

		if (!v.down('bcFormPanel').isValid()) {
			return;
		}

		const vm = me.getViewModel(),
			params = this.createProtocolRequestProtocolITO();


		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolRequest/modifyProtocolRequestProtocolData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				if (result.success) {

					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					v.fireEvent('datachanged');
					if(v.hasListener('modelmodification')){
						v.fireEvent('modelmodification');
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @return {PSAFS.protocol.request.ProtocolRequestProtocolITO}
	 */
	createProtocolRequestProtocolITO: function () {
		const protocolData = this.getViewModel().get('protocolData');

		/** @type {PSAFS.protocol.request.ProtocolRequestProtocolITO} */
		const r = BC.utils.RecordUtils.getByTOMetadata(protocolData, PSAFS.modelGen.protocol.request.ProtocolRequestProtocolITOModel.metadata);
		r.protocolBenefitList = PSAFS.component.protocol.benefitGrid.ProtocolBenefitGridController.benefitListForSubmit(r.protocolBenefitList);

		return r;
	}

});