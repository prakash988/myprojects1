/**
 * HighlightList Widget Controller
 *
 * @author petr.darbujan
 * @since 06.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.dialog.HighlightDetailWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscHighlightDetailWidgetController',

	requires: [
		'BC.i18n',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.i18n',
		'SDSC.modelGen.community.highlight.ChangedHighlightITOModel',
		'SDSC.modelGen.community.highlight.HighlightITOModel'
	],

	onShow: function (id) {
		var me = this,
			view = me.getView(),
			vm = me.getViewModel();

		id = id || this.getView().highlightId;

		view.setMasked(true);
		vm.notify();

		if (id) {
			BC.utils.RequestUtils
				.ajax({
					url: 'highlight/getHighlightConfiguration.json',
					tContext: vm.get('tContext'),
					params: {
						highlightId: id
					}
				})
				.then(function (result) {
					view.setMasked(false);
					if (result.success) {
						vm.set('highlightData', result.data);
						vm.set('deleteBtnBehavior', result.data.highlightDeletionPermissionLevel);
						view.down('bcFormPanel').setValues(result.data);
						vm.notify();
						vm.set('editing', true);
					}
				})
				.done();
		} else {
			BC.utils.RequestUtils
				.ajax({
					url: 'highlight/readHighlightConfigurationDataForNewHighlight.json',
					tContext: vm.get('tContext')
				})
				.then(function (result) {
					view.setMasked(false);
					if (result.success) {
						vm.set('highlightData', result.data);
						vm.set('deleteBtnBehavior', result.data.highlightDeletionPermissionLevel);
						view.down('bcFormPanel').setValues(result.data);
						vm.notify();
						vm.set('editing', true);
					}
				})
				.done();
		}

	},

	onDeleteHighlight: function () {
		var me = this,
			vm = this.getViewModel(),
			dialog = this.getView(),
			selectedHighlight = vm.get('selectedHighlight');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT,
			function (choice) {
				if (choice === 'yes') {
					BC.utils.RequestUtils
						.ajax({
							url: 'highlight/deleteHighlight.json',
							tContext: vm.get('tContext'),
							params: {
								highlightId: selectedHighlight.getId(),
								changeTimestamp: vm.get('highlightData.changeTimestamp')
							}
						})
						.then(function (result) {
							if (result.success) {
								dialog.fireEvent('highlightChanged');
								dialog.destroy();
							}
						})
						.done();
				}
			});
	},

	createChangedHighlightIto: function () {
		var vm = this.getViewModel(),
			view = this.getView(),
			formData = view.down('bcFormPanel').getValues(),
			highlightData = Ext.apply(vm.get('highlightData'), formData),
			/** @type {SDSC.community.highlight.ChangedHighlightITO} */
			ChangedHighlightITO = BC.utils.RecordUtils.getByTOMetadata(highlightData, SDSC.modelGen.community.highlight.ChangedHighlightITOModel.metadata);

		ChangedHighlightITO.text = view.down("bcckeHtmlEditor").getValue();
		ChangedHighlightITO.active = ChangedHighlightITO.active || false;

		return ChangedHighlightITO
	},

	createHighlightIto: function () {
		var view = this.getView(),
			formData = view.down('bcFormPanel').getValues(),
			/** @type {SDSC.community.highlight.HighlightITO} */
			highlightIto = BC.utils.RecordUtils.getByTOMetadata(formData, SDSC.modelGen.community.highlight.HighlightITOModel.metadata);

		highlightIto.text = view.down("bcckeHtmlEditor").getValue();
		highlightIto.active = highlightIto.active || false;

		return highlightIto
	},

	onSaveHighlight: function () {
		var me = this,
			view = this.getView(),
			vm = this.getViewModel(),
			highlightITO = this.createHighlightIto(),
			dialog = this.getView(),
			changedHighlightIto = this.createChangedHighlightIto();

		if (!dialog.down('bcFormPanel').validate()
			&& !(dialog.down('bcFormPanel').query("field{isValid()==false}").length === 1
				&& dialog.down('bcFormPanel').query("field{isValid()==false}")[0].xtype === 'bcCheckBox')
		) {
			return
		}

		if (view.down("bcckeHtmlEditor").getValue().length === 0) {
			BC.Msg.alert(' ', SDSC.i18n.text.PLEASE_INSERT_HIGHLIGHT_TEXT);
			return
		}

		if (vm.get('highlightData.highlightId')) {
			if (vm.get('imageFile')) {
				changedHighlightIto.imageId = null;
				dialog.setMasked(true);
				BC.utils.RequestUtils
					.uploadFile(
						vm.get('imageFile'),
						'image',
						'highlight/modifyHighlight.json',
						BC.utils.RequestUtils.encodeRequestParams({ changedHighlightITO: changedHighlightIto })
					)
					.then(function (result) {
						dialog.setMasked(false);
						if (result.success) {
							dialog.fireEvent('highlightChanged');
							dialog.destroy();
						}
					})
					.done();
			} else {
				dialog.setMasked(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'highlight/modifyHighlightWithoutImage.json',
						tContext: vm.get('tContext'),
						params: BC.utils.RequestUtils.encodeRequestParams(changedHighlightIto)
					})
					.then(function (result) {
						dialog.setMasked(false);
						if (result.success) {
							dialog.fireEvent('highlightChanged');
							dialog.destroy();
						}
					})
					.done();
			}
		} else {
			if (!vm.get('imageFile')) {
				BC.Msg.alert(' ', SDSC.i18n.text.PLEASE_ATTACH_IMAGE);
				return
			}

			dialog.setMasked(true);
			BC.utils.RequestUtils
				.uploadFile(
					vm.get('imageFile'),
					'image',
					'highlight/createNewHighlight.json',
					BC.utils.RequestUtils.encodeRequestParams({ highlightITO: highlightITO })
				)
				.then(function (result) {
					dialog.setMasked(false);
					if (result.success) {
						dialog.fireEvent('highlightChanged');
						dialog.destroy();
					}
				})
				.done();
		}
	}
});