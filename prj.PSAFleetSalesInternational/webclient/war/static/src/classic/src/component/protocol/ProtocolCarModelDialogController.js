/**
 * Protocol CarModel Dialog Controller
 *
 * @author Vivek.gn
 * @since 09-11-2020
 */
Ext.define('PSAFS.component.protocol.ProtocolCarModelDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolCarModelDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils'
	],

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			carModelBody = v.down('psafsCarModelBody'),
			mode = vm.get('tabMode');

		if (!carModelBody.isFormValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var carModelOTO = carModelBody.createCarModelOTO(),
			carModelITO = carModelBody.createCarModelITO();

		v.fireEvent('save', mode, carModelOTO, carModelITO, vm.get('protocolCarModel'));

		v.destroy();
	},

	onCancel: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (btn) {
			if (btn === 'yes') {
				v.fireEvent('cancelModification', vm.get('protocolCarModel'));
				v.destroy();
			}
		});
	},

	onClose: function () {
		this.getView().destroy();
	},

	/**
	 *
	 * @param {String | null}  mode
	 * @param {Object}  params
	 * @param {String}  protocolControllerName
	 */
	readProtocolCarModelData: function (mode, params, protocolControllerName) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = (mode === BC.utils.BehaviorUtils.modes.create) ? protocolControllerName + '/getCarModelDetailForNew.json' : protocolControllerName + '/getCarModelDetail.json';

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.admin.CarModelDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					v.down('psafsCarModelBody').setCarModelDetail(data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	}
});