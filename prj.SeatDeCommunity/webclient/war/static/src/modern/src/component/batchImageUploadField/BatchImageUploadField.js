/**
 *
 * @author adam.dressler
 * @since 11.04.2019
 */
Ext.define('SDSC.component.batchImageUploadField.BatchImageUploadField', {
	extend: 'Ext.container.Container',
	alias: 'widget.sdscBatchImageUploadField',

	requires: [
		'BC.component.DialogWindow',
		'BC.component.ImageCropBox',
		'BC.field.DisplayField',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'Ext.dataview.Component',
		'Ext.field.FileButton',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.component.batchImageUploadField.BatchImageUploadFieldViewModel',
		'SDSC.component.batchImageUploadField.GalleryImageBox',
		'SDSC.i18n'
	],

	viewModel: { type: 'sdscBatchImageUploadField' },

	layout: 'vbox',

	items: [
		{
			xtype: 'componentdataview',
			flex: 1,
			bind: {
				store: '{imageListStore}'
			},
			itemConfig: {
				xtype: 'container',
				cls: 'itemConfig',

				getCropDialog: function () {
					if (!this.cropDialog) {
						this.cropDialog = this.add({
							xtype: 'bcDialogWindow',
							lazyConfigName: 'cropDialog',
							title: SDSC.i18n.text.KEY65,
							modal: true,
							constrain: true,
							minWidth: 320,
							listeners: {
								show: 'onCropDialogShow'
							},
							items: [
								{
									xtype: 'bcImageCropBox',
									// cropRatio: '1:1',
									squareCrop: true,
									preserveRatio: true,
									bind: {
										file: '{record.image}',
										cropData: '{record.itemImageCropData}'
									}
								}
							],
							buttons: [
								'->',
								BC.Button.createButtonSave({
									handler: function () {
										// this.up('sdscBatchImageUploadField').itemViewModel.set('imageCropData', this.lookupViewModel().get('imageCropData'));
										this.up('bcDialogWindow').hide();
									},
									text: SDSC.i18n.text.ZUSCHNEIDEN,
									ui: 'action round',
									disabled: true,
									margin: '0 10 0 0',
									bind: {
										disabled: '{!record.itemImageCropData}'
									}
								}),
								BC.Button.createButtonCancel({
									ui: 'round grey',
									handler: function () {
										// var batchImageUploadField = this.up('sdscBatchImageUploadField');
										// batchImageUploadField.itemViewModel.set('itemImageCropData', batchImageUploadField.oldItemImageCropData);
										this.up('bcDialogWindow').hide();
									}
								})
							]
						})
					}

					return this.cropDialog;
				},

				height: 80,
				viewModel: true,
				listeners: {
					painted: function () {
						this.getViewModel().set('imageCropData', null);
						this.getViewModel().notify();
					}
				},
				layout: 'hbox',
				padding: '0 10 0 10',
				items: [
					{
						xtype: 'bcDisplayField',
						//bodyAlign: 'center',
						//width: 150,
						flex: 1,
						bind: {
							value: '{record.name}'
						}
					},
					{
						layout: {
							type: 'vbox',
							pack: 'center',
							align: 'center'
						},
						items: [
							{
								xtype: 'sdscGalleryImageBox',
								width: 66,
								height: 53,
								bind: {
									imageFile: '{record.image}',
									cropData: '{itemImageCropData}'
								}
							}
						]
					},
					{
						xtype: 'button',
						text: '',
						iconCls: 'x-far fa-crop',
						handler: function (btn) {
							var batchImageUploadField = this.up('sdscBatchImageUploadField');
							var itemViewModel = btn.lookupViewModel();
							batchImageUploadField.itemViewModel = btn.lookupViewModel();
							var oldItemImageCropData = itemViewModel.get('itemImageCropData');
							batchImageUploadField.oldItemImageCropData = oldItemImageCropData;
							batchImageUploadField.itemViewModel = itemViewModel;
							this.up().getCropDialog().show();
						}
					},
					BC.Button.createButtonDelete({
						iconCls: 'x-far fa-times',
						text: '',
						handler: function () {
							var index = this.up('componentdataview').indexOf(this.up());
							this.up('sdscBatchImageUploadField').lookupViewModel().getStore('imageListStore').removeAt(index);
						}
					}),
					{
						hidden: true,
						cls: 'icon-check-green',
						style: 'padding-top: 31px; text-align: center;',
						bind: {
							hidden: '{!record.isUploaded}'
						}
					},
					{
						// hidden: true,
						cls: 'x-far fa-spinner fa-spin spin-center',
						style: 'padding-top: 31px; text-align: center;',
						bind: {
							hidden: '{!record.isUploading}',
						}
					}
				]
			}
		},
		{
			xtype: 'container',
			layout: 'hbox',
			items: [
				{
					flex: 1
				},
				{
					xtype: 'filebutton',
					text: SDSC.i18n.text.GRAFIK_HOCHLADEN,
					ui: 'action round grey',
					height: 36,
					margin: '2 10 10 20',
					multiple: true,
					listeners: {
						painted: function () {
							this.onBefore('change', function () {
								var files = this.getFiles(),
									allowedTypes = ['jpeg', 'jpg', 'png', 'gif', 'ico'],
									fileExtension;

								if (files.length) {
									for (var i = 0; i < files.length; i++) {
										fileExtension = files[i].name.split('.').pop();
										if (allowedTypes.indexOf(fileExtension.toLowerCase()) === -1) {
											BC.utils.MessageUtils.showWarning(Ext.String.format(SDSC.i18n.text.KEY46, allowedTypes.join(', ')));
											return false;
										}
									}
								}
							})
						},
						change: function (fileBtn) {
							var me = this,
								fileList = fileBtn.getFiles();

							var galleryList = [];

							if (Ext.ieVersion) {

								if (fileList.length) {
									for (var i = 0; i < fileList.length; i++) {
										var file = fileList[i];
										galleryList.push({
											image: file,
											name: file.name
										})
									}
								}

								fileBtn.lookupViewModel().getStore('imageListStore').add(galleryList);
							} else {
								function getOrientation(index) {

									var fileToCheck = fileList[index];

									if (fileToCheck) {
										fileBtn.up('sdscBatchImageUploadField').getOrientation(fileList[index], function (rotation) {
											galleryList[index] = {};
											galleryList[index].rotation = rotation;
											var img = new Image;

											img.onload = function () {
												var canvas = document.createElement('canvas');

												canvas.width = img.width;
												canvas.height = img.height;

												if (rotation === 1 || rotation <= 0) {
													galleryList[index].file = fileToCheck;
													getOrientation(index + 1);
													return
												}

												if (rotation === 2) {
													fileBtn.up('sdscBatchImageUploadField').drawRotated(0, true, img, canvas, me, function (rotatedImg) {
														galleryList[index].file = rotatedImg;
														getOrientation(index + 1);
													});
													return;
												}

												if (rotation === 3) {
													fileBtn.up('sdscBatchImageUploadField').drawRotated(180, false, img, canvas, me, function (rotatedImg) {
														galleryList[index].file = rotatedImg;
														getOrientation(index + 1);
													});
													return;
												}

												if (rotation === 4) {
													fileBtn.up('sdscBatchImageUploadField').drawRotated(180, true, img, canvas, me, function (rotatedImg) {
														galleryList[index].file = rotatedImg;
														getOrientation(index + 1);
													});
													return;
												}

												if (rotation === 5) {
													fileBtn.up('sdscBatchImageUploadField').drawRotated(270, true, img, canvas, me, function (rotatedImg) {
														galleryList[index].file = rotatedImg;
														getOrientation(index + 1);
													});
													return;
												}

												if (rotation === 6) {
													fileBtn.up('sdscBatchImageUploadField').drawRotated(90, false, img, canvas, me, function (rotatedImg) {
														galleryList[index].file = rotatedImg;
														getOrientation(index + 1);
													});
													return;
												}

												if (rotation === 7) {
													fileBtn.up('sdscBatchImageUploadField').drawRotated(90, true, img, canvas, me, function (rotatedImg) {
														galleryList[index].file = rotatedImg;
														getOrientation(index + 1);
													});
													return;
												}

												if (rotation === 8) {
													fileBtn.up('sdscBatchImageUploadField').drawRotated(270, false, img, canvas, me, function (rotatedImg) {
														galleryList[index].file = rotatedImg;
														getOrientation(index + 1);
													});
													return;
												}

												fileBtn.up('sdscBatchImageUploadField').publishState('file', file);
											};

											img.src = URL.createObjectURL(fileToCheck, img.width, img.height);
										});
									} else {
										for (var i = 0; i < fileList.length; i++) {
											galleryList[i].image = galleryList[i].file;
											galleryList[i].name = fileList[i].name;
											galleryList[i].index = fileList[i].index;
										}

										fileBtn.lookupViewModel().getStore('imageListStore').add(galleryList);
									}
								}

								getOrientation(0);
							}

						}
					}
				}
			]
		}
	],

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

	drawRotated: function (degrees, mirror, image, canvas, me, callback) {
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
			callback(file1);
		}, 'image/jpeg');
	},

	uploadImages: function () {
		var me = this,
			imageListStore = this.getViewModel().get('imageListStore'),
			galleryItems = imageListStore.getSimpleDataArray();

		var uploadGalleryItem = function (index) {
			if (galleryItems[index]) {
				var itemToUpload = galleryItems[index];

				imageListStore.getAt(index).set('isUploading', true);

				BC.utils.RequestUtils
					.uploadFile(
						itemToUpload.image,
						'image',
						'system/insertImage.upmedia',
						BC.utils.RequestUtils.encodeRequestParams({
							imageCropData: itemToUpload.itemImageCropData || null
						})
					)
					.then(function (result) {
						var data = result.data;
						if (result.success) {
							imageListStore.getAt(index).set('isUploading', false);
							imageListStore.getAt(index).set('isUploaded', true);

							itemToUpload.id = data.id;
							itemToUpload.text = data.text;

							uploadGalleryItem(index + 1);
						} else {
							// v.setLoading(false);
						}
					})
					.done();
			} else {
				me.fireEvent('imagesUploaded', galleryItems)
			}
		};

		uploadGalleryItem(0)
	}
});