/**
 * Administration console controller
 *
 * @author priyanka.khatawate
 * @since 05.06.2019
 */
Ext.define('SDSC.view.admin.AdministrationConsoleController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscAdministrationConsoleController',

	uses: [
		'BC.utils.RequestUtils',
		'BC.utils.TaskUtils',
		'SDSC.modelGen.admin.AdministrationConsoleActionItemOTOModel'
	],

	onAdministrationConsoleDialogShow: function () {
		var me = this,
			vm = me.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readAdministrationConsole.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type SDSC.admin.AdministrationConsoleOTO  */
				var data = result.data;

				if (result.success && data) {
					data.actionList = me.translateNotificationList(data.actionList);
					vm.set('serverInfo', data.serverInfo);
					vm.set('administrationConsoleRecord', data);

					vm.notify();
				}
			})
			.done();

	},

	onAdministrationConsoleDialogPerform: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			record = vm.get('administrationConsoleRecord'),
			actionList = this.translateNotificationList(record.actionList),
			params = { actionList: actionList };

		BC.utils.TaskUtils.runTaskProcess({
			processTitle: 'Task progress',
			requestConfig: {
				url: 'admin/performAdministrationConsoleAction.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			},
			tContext: vm.get('tContext'),
			finishCallbackFn: function (data, isSuccess) {
				if (isSuccess === true) {
					v.close();
				}
			}
		}, true);

	},
	/**
	 * @private
	 *
	 * Translates Administration console action from an array to an object { 0: AdministrationConsoleActionItemOTO, 1: AdministrationConsoleActionItemOTO, 2: AdministrationConsoleActionItemOTO } and back.
	 * This formatting is mandatory for the ease of data binding.
	 *
	 * @param {Array/Object} actionItem
	 * @return {Object/String[]} either Object if we are translating an array or a coma separated selected Actions array if we are translating from an object
	 */
	translateNotificationList: function (actionItem) {
		var result, i;

		if (Ext.isArray(actionItem)) {
			result = {};
			i = actionItem.length;
			while (i--) {
				result[i] = actionItem[i];
			}
		} else if (Ext.isObject(actionItem)) {
			var fAdministrationConsoleActionItemOTO = SDSC.modelGen.admin.AdministrationConsoleActionItemOTOModel.metadata;
			result = [];
			for (i in actionItem) {
				if (actionItem.hasOwnProperty(i) && actionItem[i][fAdministrationConsoleActionItemOTO.selected.name]) {
					result.push(actionItem[i][fAdministrationConsoleActionItemOTO.administrationConsoleAction.name].id);
				}
			}
		}
		return result;
	}
});