/**
 * Custom Widget Configuration Controller
 *
 * @author Divya Sharma
 * @since 16-08-2017
 */
Ext.define('SDSC.view.admin.CustomWidgetConfigurationController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscCustomWidgetConfigurationController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RequestUtils'
	],

	uses: [
		'SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel'
	],

	onRefresh: function () {

		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'admin/readWidgetPosition.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type SDSC.admin.competition.CustomWidgetConfigurationOTO
				 **/
				var data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('widgetData', data);
						vm.set('imgHeight', data.imageHeight);
						vm.set('widgetMode', BC.utils.BehaviorUtils.modes.view);
						vm.set('title', data.title);
						vm.notify();
					});
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * We have to re-render the title otherwise the height of panel's header is incorrect
	 * this method is called twice- first time by panel and second time from text field title
	 * @param {Ext.panel.Panel} panel
	 * @param {string} newTitle
	 */
	onTitleChange: function (panel, newTitle) {
		this.getViewModel().set('title', newTitle);
	},

	onChange: function (c, n, o) {
		if (c.fileInputEl) {
			c.publishState('file', c.fileInputEl.dom.files[0]);
		}
		this.getViewModel().set('imageChanged', true);
	},

	onPositionChange: function (c, n, o) {
		this.getViewModel().set('widgetPosition', n)
	},

	/**
	 * @param {Ext.form.field.Field} component
	 * @param {Object} newValue
	 * @param {Object} oldValue
	 */
	onLinkEnableChange: function (component, newValue, oldValue) {
		var vm = this.getViewModel(),
			metadata = SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata,
			data = vm.get('widgetData');

		if (!component.hasFocus || !data) {
			return;
		}
		vm.set('widgetData.' + metadata.competition.name, null);
		vm.set('widgetData.' + metadata.linkUrl.name, null);
		vm.set('widgetData.' + metadata.linkType.name, null);
	},

	onLinkTypeSelect: function (c, n) {
		var vm = this.getViewModel(),
			metadata = SDSC.modelGen.admin.competition.CustomWidgetConfigurationOTOModel.metadata,
			data = vm.get('widgetData');

		if (data) {
			vm.set('widgetData.' + metadata.competition.name, null);
			vm.set('widgetData.' + metadata.linkUrl.name, null);
		}
	},

	onSave: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.setLoading();

		/**
		 * @type {SDSC.admin.competition.CustomWidgetConfigurationITO} params
		 */
		var params = this.createCustomWidgetConfigurationITO();

		if (params.imageChanged) {
			BC.utils.RequestUtils
				.uploadFile(
					vm.get('imageFile'),
					'image',
					'admin/modifyCustomWidgetConfigurationWithImage.json',
					BC.utils.RequestUtils.encodeRequestParams({ customWidgetConfiguration: params })
				)
				.then(function (result) {
						if (result.success) {
							me.onRefresh(v);
						}
					},
					v.setLoading(false))
				.done();
		}
		else {
			BC.utils.RequestUtils
				.ajax({
						url: 'admin/modifyCustomWidgetConfiguration.json',
						params: BC.utils.RequestUtils.encodeRequestParams({ customWidgetConfiguration: params })
					}
				)
				.then(function (result) {
						if (result.success) {
							me.onRefresh(v);
						}
					},
					v.setLoading(false))
				.done();
		}
	},

	onCancel: function () {
		this.onRefresh();
	},

	/**
	 *
	 * @returns {SDSC.admin.competition.CustomWidgetConfigurationITO}
	 */
	createCustomWidgetConfigurationITO: function () {
		var vm = this.getViewModel(),
			/** @type {SDSC.admin.competition.CustomWidgetConfigurationITO} */
			r = {};

		/** @type {SDSC.admin.competition.CustomWidgetConfigurationOTO} */
		var widgetData = vm.get('widgetData');

		r.active = widgetData.active;
		r.changeTimestamp = widgetData.changeTimestamp;
		r.imageChanged = vm.get('imageChanged');
		r.linkEnabled = widgetData.linkEnabled;
		r.linkType = widgetData.linkType;
		r.linkUrl = widgetData.linkUrl;
		r.competitionId = Ext.isObject(widgetData.competition) ? widgetData.competition.id : widgetData.competition;
		r.position = vm.get('widgetPosition');
		r.text = widgetData.text;
		r.title = widgetData.title;

		return r;
	},

	onEdit: function () {
		var vm = this.getViewModel();
		vm.set('widgetMode', BC.utils.BehaviorUtils.modes.edit);
	}

});