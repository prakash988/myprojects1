/**
 *
 * @author adam.dressler
 * @since 07.03.2019
 */
Ext.define('SDSC.community.widgets.highlight.dialog.HighlightDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscHighlightDialog',

	requires: [
		'BC.Button',
		'BC.field.Checkbox',
		'BC.field.NumberField',
		'BC.field.TextField',
		'BC.form.FormPanel',
		'BC.utils.MessageUtils',
		'BCCKE.HtmlEditor',
		'Ext.data.validator.Url',
		'Ext.field.FileButton',
		'Ext.layout.HBox',
		'SDSC.component.batchImageUploadField.GalleryImageBox',
		'SDSC.i18n',
		'SDSC.modelGen.community.highlight.HighlightITOModel'
	],

	controller: 'sdscHighlightDetailWidgetController',
	viewModel: { type: 'sdscHighlightDetailWidgetViewModel' },

	title: SDSC.i18n.text.HIGHLIGHT,

	modal: true,

	listeners: {
		show: function () {
			this.lookupController().onShow(this.highlightId);
		}
	},

	width: 500,
	//height: 580,

	items: [
		{
			xtype: 'bcFormPanel',
			buttons: [
				BC.Button.createButtonDelete({
					ui: 'action round',
					margin: '0 10 0 0',
					handler: 'onDeleteHighlight',
					bind: {
						permissionLevel: '{deleteBtnBehavior}'
					}
				}),
				'->',
				BC.Button.createButtonSave({
					formBind: true,
					ui: 'action round',
					margin: '0 10 0 0',
					handler: 'onSaveHighlight'
				}),
				BC.Button.createButtonCancel({
					ui: 'action round grey',
					handler: function (button) {
						button.up('bcDialogWindow').destroy();
					}
				})
			],
			items: [
				{
					xtype: 'bcTextField',
					labelAlign: 'left',
					label: SDSC.i18n.text.KEY126,
					metadata: SDSC.modelGen.community.highlight.HighlightITOModel.metadata.title,
					required: true,
					allowBlank: false
				},
				{
					xtype: 'bcTextField',
					labelAlign: 'left',
					label: SDSC.i18n.text.KEY82,
					validators: 'url',
					metadata: SDSC.modelGen.community.highlight.HighlightITOModel.metadata.linkUrl,
					required: true,
					allowBlank: false
				},
				{
					xtype: 'bcNumberField',
					labelAlign: 'left',
					label: SDSC.i18n.text.SORT_ORDER,
					metadata: SDSC.modelGen.community.highlight.HighlightITOModel.metadata.sortOrder,
					required: true,
					allowBlank: false
				},
				{
					xtype: 'bcCheckBox',
					label: SDSC.i18n.text.KEY103,
					metadata: SDSC.modelGen.community.highlight.HighlightITOModel.metadata.active,
					required: true,
					allowBlank: false,
					isFormField: false
				},
				{
					xtype: 'container',
					layout: 'hbox',
					items: [
						{
							flex: 1,
							padding: '13 0 0 0',
							bind: {
								html: '{fileName}'
							}
						},
						{
							xtype: 'filebutton',
							iconCls: 'fas fa-pencil',
							text: SDSC.i18n.text.IMAGE,
							ui: 'white',
							margin: '2 0 10 20',
							bind: {
								file: '{imageFile}'
							},
							setFile: function (file) {
								if (!file) {
									// this.reset();
								}
							},
							listeners: {
								painted: function () {
									this.onBefore('change', function () {
										var filename = this.buttonElement.dom.value,
											allowedTypes = ['jpeg', 'jpg', 'png', 'gif', 'ico'],
											fileExtension;

										if (filename) {
											fileExtension = filename.split('.').pop();
											if (allowedTypes.indexOf(fileExtension.toLowerCase()) === -1) {
												BC.utils.MessageUtils.showWarning(Ext.String.format(SDSC.i18n.text.KEY46, allowedTypes.join(', ')));
												return false;
											}
										}
									})
								},
								change: function () {
									var me = this;
									me.lookupViewModel().set('fileName', '');
									if (this.getFiles().length === 1 && this.getFiles()[0]) {
										me.publishState('file', me.getFiles()[0]);
										me.lookupViewModel().set('fileName', me.getFiles()[0].name)
									}
								}
							}
						}
					]
				},
				{
					xtype: 'sdscGalleryImageBox',
					height: 200,
					hidden: true,
					cls: 'highlight-imageBox',
					bind: {
						hidden: '{!imageFile && !highlightData.imageId}',
						imageFile: '{imageFile}',
						imageId: '{highlightData.imageId}'
					}
				},
				{
					xtype: 'bcckeHtmlEditor',
					editing: false,
					bind: {
						value: '{highlightData.text}',
						editing: '{editing}'
					},
					editorHeight: 200,
					editorConfig: {
						toolbar: [
							{
								name: 'document',
								groups: ['mode', 'document', 'doctools'],
								items: ['-', 'Save', 'NewPage', 'Preview', 'Print', '-', 'Templates']
							},
							{
								name: 'clipboard',
								groups: ['clipboard', 'undo'],
								items: ['PasteText']
							},
							{ name: 'editing', groups: ['find', 'selection', 'spellchecker'], items: [] },
							{
								name: 'forms',
								items: []
							},
							'/',
							{
								name: 'basicstyles',
								groups: ['basicstyles', 'cleanup'],
								items: ['Bold', 'Italic', 'Underline', 'Strike', '-', 'RemoveFormat']
							},
							{
								name: 'paragraph',
								groups: ['list', 'indent', 'blocks', 'align', 'bidi'],
								items: ['Outdent', 'Indent', '-', 'CreateDiv', '-', 'JustifyLeft', 'JustifyCenter', 'JustifyRight', 'JustifyBlock', '-', 'BidiLtr', 'BidiRtl', 'Language']
							},
							{ name: 'links', items: ['Link', 'Unlink'] },
							{ name: 'insert', items: [] },
							'/',
							{ name: 'styles', items: ['Font', 'FontSize'] },
							{ name: 'colors', items: [] },
							{ name: 'tools', items: ['ShowBlocks'] },
							{ name: 'about', items: [] }
						]
					}
				}
			]
		}
	]
});