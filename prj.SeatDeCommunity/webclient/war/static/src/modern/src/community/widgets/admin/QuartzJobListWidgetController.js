/**
 * @author simon.kohout
 * @since 03.04.2019
 */
Ext.define('SDSC.community.widgets.admin.QuartzJobListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscQuartzJobListWidgetController',

	uses: [
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'BCQRZ.i18n'
	],

	onRefresh: function () {
		var store = this.getStore('quartzJobListStore');
		if (store) {
			store.reload();
		}
	},

	keyValueRenderer: function (val) {
		return Ext.isObject(val) ? val.text : val;
	},

	onJobExecute: function (quartzJobId) {
		var me = this;

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/executeQuartzJob.json',
				params: {
					quartzJobId: quartzJobId
				}
			})
			.then(function (result) {
				if (result.success) {
					BC.utils.MessageUtils.showMsgBox({
						msg: BCQRZ.i18n.text.KEY12,
						type: BC.utils.MessageUtils.types.INFO
					});
					me.onRefresh();
				}

			})
			.done();
	},

	/**
	 * @param {Ext.dataview.List} component
	 * @param {Ext.list.Location} location
	 */
	onJobClick: function (component, location) {
		if (!location.cell || !location.cell.dataIndex) {
			return;
		}
		var v = this.getView(),
			selectedQuartzJob = location.record,
			dialog = v.getQuartzJobDialog(),
			dVm = dialog.getViewModel();

		dVm.set('quartJobId', selectedQuartzJob.getId());
		dialog.show();
	}
});