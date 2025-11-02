/**
 *
 * @author simon.kohout
 * @since 17.04.2019
 */
Ext.define('SDSC.community.widgets.admin.QuartzJobDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscQuartzJobDialogController',


	uses: [
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BCQRZ.i18n',
		'BCQRZ.modelGen.job.QuartzJobITOModel'
	],

	onShow: function () {

		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setMasked(true);
		vm.notify();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readQuartzJobDetail.json',
				tContext: vm.get('tContext'),
				params: {
					quartzJobId: vm.get('quartJobId')
				}
			})
			.then(function (result) {
				/** @type {BCQRZ.job.QuartzJobDetailOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('quartzJobDetailRecord', data);
					//vm.set('deleteBtnBehavior', result.data.highlightDeletionPermissionLevel);
					v.down('bcFormPanel').setValues(result.data);
				}
				v.setMasked(false);
			})
			.done();

	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/** @type {BCQRZ.job.QuartzJobITO} */
			params = this.createQuartzJobITO();

		v.setMasked(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/modifyQuartzJob.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					v.fireEvent('datachanged');
					v.destroy();
				} else {
					v.setMasked(false);
				}
			})
			.done();
	},

	/**
	 * @return {BCQRZ.modelGen.job.QuartzJobITOModel}
	 */
	createQuartzJobITO: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			formData = v.down('bcFormPanel').getValues(),
			jobData = Ext.apply(vm.get('quartzJobDetailRecord'), formData),
			/** @type {SDSC.community.highlight.HighlightITO} */
			metadata = BCQRZ.modelGen.job.QuartzJobITOModel.metadata;

		/**
		 * @type {BCQRZ.job.QuartzJobITO}
		 */
		var r = BC.utils.RecordUtils.getByTOMetadata(jobData, metadata);
		r.jobActive = r.jobActive || false;
		return r;
	},

	oncCancel: function () {
		var v = this.getView();
		v.destroy();
	},

	onExecuteQuartzJob: function () {
		var me = this,
			vm = me.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/executeQuartzJob.json',
				tContext: vm.get('tContext'),
				params: {
					quartzJobId: vm.get('quartJobId')
				}
			})
			.then(function (result) {
				if (result.success) {
					BC.utils.MessageUtils.showMsgBox({
						msg: BCQRZ.i18n.text.KEY12,
						type: BC.utils.MessageUtils.types.INFO
					});
				}
			})
			.done();
	}
});