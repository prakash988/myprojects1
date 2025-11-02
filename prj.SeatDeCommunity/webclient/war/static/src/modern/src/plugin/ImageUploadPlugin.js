/**
 * ImageUploadPlugin
 *
 * @author Sreeraj Rajappan
 * @since 04-12-2018
 */
Ext.define('SDSC.plugin.ImageUploadPlugin', {
	extend: 'Ext.plugin.Abstract',
	alias: 'plugin.sdscImageUploadPlugin',

	requires: [
		'BC.i18n',
		'BC.utils.MessageUtils',
		'Ext.layout.Fit',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	uses: [
		'BC.component.DialogWindow',
		'BC.component.ImageCropBox',
		'BC.utils.RequestUtils',
		'Ext.field.FileButton'
	],

	config: {
		/**
		 * @cfg {Object} cropBoxConfig config object for the crop box
		 */
		cropBoxConfig: {
			xtype: 'bcImageCropBox',
			squareCrop: false,
			preserveRatio: true
		},
		/**
		 * @cfg {Object} allowedImageTypesfs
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
		this.createTmpFileButton();
		cmp.on({ editorPluginsLoaded: this.onEditorPluginsLoaded, scope: this });
	},

	//this temporary file button will be destroyed to reset the fileButton each time
	createTmpFileButton: function () {
		var cmp = this.getCmp(),
			parent = cmp.up(this.parentSelector);

		if (this.fileButton) {
			//this.fileButton.un('change');
			this.fileButton.destroy();
		}
		this.fileButton = parent.add({
			xtype: 'filebutton',
			hidden: true,
			width: 0,
			height: 0,
			listeners: {
				change: this.onFileInputChange.bind(this)
			}
		});
	},

	getOrientation: function (file, callback) {
		var reader = new FileReader();

		reader.onload = function (event) {
			var view = new DataView(event.target.result);

			if (view.getUint16(0, false) !== 0xFFD8) return callback(-2);

			var length = view.byteLength,
				offset = 2;

			while (offset < length) {
				var marker = view.getUint16(offset, false);
				offset += 2;

				if (marker === 0xFFE1) {
					if (view.getUint32(offset += 2, false) != 0x45786966) {
						return callback(-1);
					}
					var little = view.getUint16(offset += 6, false) == 0x4949;
					offset += view.getUint32(offset + 4, little);
					var tags = view.getUint16(offset, little);
					offset += 2;

					for (var i = 0; i < tags; i++)
						if (view.getUint16(offset + (i * 12), little) == 0x0112)
							return callback(view.getUint16(offset + (i * 12) + 8, little));
				} else if ((marker & 0xFF00) != 0xFF00) break;
				else offset += view.getUint16(offset, false);
			}
			return callback(-1);
		};

		reader.readAsArrayBuffer(file.slice(0, 64 * 1024));
	},
	drawRotated: function (degrees, mirror, image, canvas, me) {
		var ctx = canvas.getContext("2d"),
			cw = canvas.width,
			ch = canvas.height;

		ctx.clearRect(0, 0, canvas.width, canvas.height);
		ctx.save();

		if (degrees === 0) {
			if (mirror) {
				ctx.scale(-1, 1);
				ctx.drawImage(image, 0, 0, cw * -1, ch);
			}
		}

		if (degrees === 90) {
			canvas.width = ch;
			canvas.height = cw;
			cw = canvas.width;
			ch = canvas.height;

			ctx.translate(cw, ch / cw);
			ctx.rotate(90 * Math.PI / 180);

			if (mirror) {
				ctx.scale(-1, 1);
				ctx.drawImage(image, 0, 0, ch * -1, cw);
			} else {
				ctx.drawImage(image, 0, 0);
			}
		}

		if (degrees === 180) {
			canvas.width = image.width;
			canvas.height = image.height;

			ctx.translate(canvas.width, canvas.height);
			ctx.rotate(degrees * Math.PI / 180);

			if (mirror) {
				ctx.scale(-1, 1);
				ctx.drawImage(image, 0, 0, cw * -1, ch);
			} else {
				ctx.drawImage(image, 0, 0);
			}
		}

		if (degrees === 270) {
			canvas.width = ch;
			canvas.height = cw;

			ctx.translate(canvas.width / 2, canvas.height / 2);
			ctx.rotate(degrees * Math.PI / 180);

			if (mirror) {
				ctx.scale(-1, 1);
				ctx.drawImage(image, -image.width / 2, -image.height / 2);
			} else {
				ctx.drawImage(image, -image.width / 2, -image.height / 2);
			}
		}

		ctx.restore();

		canvas.toBlob(function (blob) {
			var newImg = document.createElement('img'),
				url = URL.createObjectURL(blob);

			var file1 = new File([blob], "capture.jpg", {
				type: 'image/png'
			});

			newImg.src = url;

			// this is final callback
			var w = Math.max(document.documentElement.clientWidth, window.innerWidth || 0);
			var h = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);

			me.dialog.setWidth(image.width);
			me.dialog.showAt({
				x: w / 2 - me.dialog.el.dom.getBoundingClientRect().width / 2,
				y: h / 2 - me.dialog.el.dom.getBoundingClientRect().height / 2
			});
			me.cropBox.setWidth(image.width);
			me.cropBox.setFile(file1);
			// this is final callback

		}, 'image/jpeg');
	},

	onFileInputChange: function (fileButton) {
		var me = this,
			cmp = this.getCmp(),
			file = fileButton.element.query('input')[0].files[0],
			allowedTypes = this.getAllowedImageTypes(),
			msg, type;

		if (!file) {
			return;
		}

		if (!this.dialog) {
			var parentContainer = this.getCmp().up(this.parentSelector),
				saveBtn = Ext.widget({
						xtype: 'button',
						ui: 'action round',
						margin: '0 10 0 0',
						text: BC.i18n.text.common.btn.save.LABEL,
						handler: this.onImageSave.bind(this)
					}
				);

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
				// minWidth: 320,
				layout: {
					type: 'vbox',
					align: 'center'
				},
				width: '70%',
				maxWidth: 700,
				buttons: [
					saveBtn,
					{
						xtype: 'button',
						ui: 'action round grey',
						text: BC.i18n.text.common.btn.cancel.LABEL,
						handler: this.onImageCancel.bind(this)
					}
				],
				items: [this.cropBox]
			});
		}

		if (allowedTypes[file.type && file.type.substring('image/'.length)]
			&& (!cmp.hasListener('beforeCropDialogShow') || cmp.fireEvent('beforeCropDialogShow', this, me.dialog) !== false)) {

			me.getOrientation(file, function (orientation) {
				var img = new Image;
				img.onload = function () {
					var canvas = document.createElement('canvas');

					canvas.width = img.width;
					canvas.height = img.height;

					if (orientation === 1 || orientation <= 0) {
						// this is final callback
						var w = Math.max(document.documentElement.clientWidth, window.innerWidth || 0);
						var h = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);

						me.dialog.setWidth(img.width);
						me.dialog.showAt({
							x: w / 2 - me.dialog.el.dom.getBoundingClientRect().width / 2,
							y: h / 2 - me.dialog.el.dom.getBoundingClientRect().height / 2
						});
						me.cropBox.setWidth(img.width);
						me.cropBox.setFile(file);
						// this is final callback
						return
					}

					if (orientation === 2) {
						me.drawRotated(0, true, img, canvas, me);
						return;
					}

					if (orientation === 3) {
						me.drawRotated(180, false, img, canvas, me);
						return;
					}

					if (orientation === 4) {
						me.drawRotated(180, true, img, canvas, me);
						return;
					}

					if (orientation === 5) {
						me.drawRotated(270, true, img, canvas, me);
						return;
					}

					if (orientation === 6) {
						me.drawRotated(90, false, img, canvas, me);
						return;
					}

					if (orientation === 7) {
						me.drawRotated(90, true, img, canvas, me);
						return;
					}

					if (orientation === 8) {
						me.drawRotated(270, false, img, canvas, me);
						return;
					}

					// this is final callback
					var w = Math.max(document.documentElement.clientWidth, window.innerWidth || 0);
					var h = Math.max(document.documentElement.clientHeight, window.innerHeight || 0);

					me.dialog.setWidth(img.width);
					me.dialog.showAt({
						x: w / 2 - me.dialog.el.dom.getBoundingClientRect().width / 2,
						y: h / 2 - me.dialog.el.dom.getBoundingClientRect().height / 2
					});
					me.cropBox.setWidth(img.width);
					me.cropBox.setFile(file);
					// this is final callback
				};

				img.src = URL.createObjectURL(file, img.width, img.height);
			});
		} else {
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
		this.fileButton.element.query('input')[0].click();
	},

	onImageSave: function () {

		var me = this,
			cmp = me.getCmp(),
			imageCropData = this.cropBox.cropData;

		me.dialog.mask();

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
				me.dialog.unmask();
			}, me.dialog.unmask.bind(me.dialog, false))
			.done();
	},

	onImageCancel: function () {
		var cmp = this.getCmp();
		if (cmp.hasListener('cropDialogHide')) {
			cmp.fireEvent('cropDialogHide', this, this.dialog);
		}
		this.createTmpFileButton();
		this.dialog.hide();
		cmp.focus();
	}
});
