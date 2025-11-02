/**
 * Protocol Base Condition Option Detail Dialog Controller
 *
 * @author bretislav.kindl
 * @since 13.09.2022
 */
Ext.define('PSAFS.view.protocol.condition.option.detail.ProtocolBaseConditionOptionDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolBaseConditionOptionDetailDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionITOModel'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading(true);

		let params = { protocolBaseConditionOptionId: vm.get('protocolBaseConditionOptionId') },
			url = 'protocolBaseCondition/readProtocolBaseConditionOptionDetail.json';

		BC.utils.RequestUtils.ajax({
			url: url,
			params: BC.utils.RequestUtils.encodeRequestParams(params)
		})
			.then(function (result) {
				/** @param {PSAFS.protocol.condition.ProtocolBaseConditionOptionDetailOTO} data */
				const data = result.data;

				if (result.success) {
					vm.set('baseConditionOptionRecord', data);
				}
			})
			.always(function () {
				v.setLoading(false);
			})
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCancelEdit: function (component, e) {
		if (this.getViewModel().get('dialogMode') == BC.utils.BehaviorUtils.modes.edit) {
			this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		} else {
			this.getView().destroy();
		}
	},

	onDialogOk: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading(true);

		let params = BC.utils.RecordUtils.getByTOMetadata(vm.get('baseConditionOptionRecord'), PSAFS.modelGen.protocol.condition.ProtocolBaseConditionOptionITOModel.metadata),
			url = 'protocolBaseCondition/modifyProtocolBaseConditionOption.json';

		BC.utils.RequestUtils.ajax({
			url: url,
			params: BC.utils.RequestUtils.encodeRequestParams(params)
		})
			.then(function (result) {
				if (result.success) {
					v.fireEvent('datachanged');
					me.onCancelEdit();
				}
			})
			.done();
	}
});