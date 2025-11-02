/**
 * planer detail tab controller
 *
 * @author Ladislav Solana
 * @since 4.2.2019
 */
Ext.define('HDSM.view.admin.nachricht.NachrichtDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmNachrichtDetailTabController',

	requires: [
		'BC.utils.BehaviorUtils',
	],

	uses: [
		'BC.utils.RequestUtils',
	],

	onRefresh: function () {
		const me = this,
			  view = this.getView(),
			  vm = this.getViewModel();
		view.setLoading(true);
		vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
		BC.utils.RequestUtils
			.ajax({
				url: `system/readNachricht.json`,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;
				if (result.success && data) {
					vm.set('nachrichtData', data);
				}
				view.setLoading(false);
			})
			.done();
	},

	onEdit: function () {
		let vm = this.getViewModel();
		vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCancel: function () {
		this.onRefresh();
	},

	onSave: function () {
		let vm = this.getViewModel(),
			view = this.getView();

		/** @type {HDSM.system.NachrichtOTO} */
		const params = this.getViewModel().get('nachrichtData');

		BC.utils.RequestUtils
			.ajax({
				url: `system/updateNachricht.json`,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function () {
				vm.set('masterTabMode', BC.utils.BehaviorUtils.modes.view);
				view.setLoading(false);
			})
			.done();
	}
});
