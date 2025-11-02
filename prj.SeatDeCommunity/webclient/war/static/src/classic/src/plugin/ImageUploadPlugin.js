/**
 * A plugin for a BCCKE.HtmlEditor that adds a button for file upload.
 *
 * @author jan.milota
 * @since 13.02.2017
 */
Ext.define('SDSC.plugin.ImageUploadPlugin', {
	extend: 'Ext.AbstractPlugin',
	alias: 'plugin.sdscImageUploadPlugin',

	requires: [
		'SDSC.i18n'
	],

	uses: [
		'BC.component.Button',
		'BC.component.DialogWindow',
		'BC.component.ImageCropBox',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.form.field.FileButton',
		'SDSC.EnumMetadata'
	],

	config: {
		/**
		 * @cfg {Object} cropBoxConfig config object for the crop box
		 */
		cropBoxConfig: {
			xtype: 'bcImageCropBox',
			squareCrop: false,
			preserveRatio: false
		},
		/**
		 * @cfg {Object} allowedImageTypes
		 */
		allowedImageTypes: { jpeg: 1, jpg: 1, png: 1, gif: 1, ico: 1 }
	},

	/**
	 * @cfg {String} parentSelector query selector for finding a parent to insert the crop dialog to
	 */
	parentSelector: 'container',

	/**
	 * @private
	 */
	dialog: null,
	/**
	 * @private
	 */
	cropBox: null,
	/**
	 * @private
	 */
	fileButton: null,

	init: function (cmp) {

		var parent = cmp.up(this.parentSelector);

		if (!Ext.isDefined(cmp.editor)) {
			throw 'This plugin has to be used for a component with a CKEditor!';
		}
		if (!parent || !parent.isContainer) {
			throw 'The `parentSelector` config must be able to select a container!';
		}

		this.setCmp(cmp);

		this.fileButton = parent.add({
			xtype: 'filebutton',
			hidden: true,
			width: 0,
			height: 0,
			listeners: {
				change: this.onFileInputChange.bind(this)
			}
		});

		cmp.on({ editorPluginsLoaded: this.onEditorPluginsLoaded, scope: this });
	},

	onFileInputChange: function (fileButton) {

		var me = this,
			cmp = this.getCmp(),
			file = fileButton.fileInputEl.dom.files[0],
			allowedTypes = this.getAllowedImageTypes(),
			msg, type;

		if (!file) {
			return;
		}

		if (!this.dialog) {

			var parentContainer = this.getCmp().up(this.parentSelector),
				saveBtn = Ext.widget(BC.component.Button.createButtonSave({
					handler: this.onImageSave.bind(this)
				}));

			this.cropBox = Ext.widget(this.getCropBoxConfig());
			this.cropBox.on({
				changeCrop: function (cmp, cropData) {
					saveBtn.setDisabled(!cropData);
				}
			});

			this.dialog = parentContainer.add({
				xtype: 'bcDialogWindow',
				modal: true,
				constrain: true,
				title: SDSC.i18n.text.KEY72,
				minWidth: 240,
				buttons: [
					saveBtn,
					BC.component.Button.createButtonCancel({
						handler: this.onImageCancel.bind(this)
					})
				],
				items: [this.cropBox]
			});
		}

		if (allowedTypes[file.type && file.type.substring('image/'.length)]
			&& (!cmp.hasListener('beforeCropDialogShow') || cmp.fireEvent('beforeCropDialogShow', this, me.dialog) !== false)) {

			me.dialog.show();
			me.dialog.setLoading();
			me.cropBox.on({ changeCrop: me.dialog.setLoading.bind(me.dialog, false), single: true });
			me.cropBox.setFile(file);
		}
		else {
			msg = '';
			for (type in allowedTypes) {
				// The config will have been prototype chained by now -> we cannot perform loop filtering
				//noinspection JSUnfilteredForInLoop
				msg += msg.length ? (', ' + type) : type;
			}
			BC.utils.MessageUtils.showWarning(Ext.String.format(SDSC.i18n.text.KEY46, msg));
		}
	},

	onEditorPluginsLoaded: function (ev) {

		ev.editor.addCommand('uploadImage', {
			exec: this.onImageUploadClick.bind(this)
		});

		ev.editor.ui.addButton('imageUpload', {
			label: 'Upload Image',
			command: 'uploadImage',
			toolbar: 'insert,2',
			// CKEditor generates a class called '.cke_button__sdsc-upload-image_icon'. See 'HtmlEditor.scss' for styling.
			icon: 'sdsc-upload-image'
		});
	},

	onImageUploadClick: function () {
		this.fileButton.fileInputEl.dom.click();
	},

	onImageSave: function () {

		var me = this,
			cmp = me.getCmp(),
			imageCropData = this.cropBox.getCropData();

		me.dialog.setLoading();

		BC.utils.RequestUtils
			.uploadFile(
				this.cropBox.getFile(),
				'image',
				'system/insertImage.upmedia',
				BC.utils.RequestUtils.encodeRequestParams({
					imageCropData: imageCropData
				})
			)
			.then(function (result) {

				var w = imageCropData.width, h = imageCropData.height,
					maxW = 640, maxH = 480,
					scale,
					/** @type {BC.KeyValueOTO} */
					data = result.data;

				if (result.success && data) {

					me.dialog.hide();

					if (scale = w > maxW || h > maxH ? Math.min(maxW / w, maxH / h) : null) {
						w = w * scale >> 0;
						h = h * scale >> 0;
					}

					cmp.setValue(
						(cmp.getValue() || '') + Ext.String.format(
							'<p><img src="system/readImage.downmedia?imageId={0}&imageType={1}" style="width:{2}px; height:{3}px;"/></p>',
							data.id, SDSC.EnumMetadata.resource.ImageType.constants.MEDIUM.name, w, h
						)
					);

					me.onImageCancel();
				}
				me.dialog.setLoading(false);
			}, me.dialog.setLoading.bind(me.dialog, false))
			.done();
	},

	onImageCancel: function () {
		var cmp = this.getCmp();
		if (cmp.hasListener('cropDialogHide')) {
			cmp.fireEvent('cropDialogHide', this, this.dialog);
		}
		this.fileButton.reset();
		this.dialog.hide();
	}
});
