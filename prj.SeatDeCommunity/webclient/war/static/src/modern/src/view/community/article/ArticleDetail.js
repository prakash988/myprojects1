/**
 *
 * @author adam.dressler
 * @since 17.12.2018
 */
Ext.define('SDSC.view.community.article.ArticleDetail', {
	extend: 'Ext.Container',
	alias: 'widget.sdscArticleDetail',

	requires: [
		'BC.Button',
		'BC.EnumMetadata',
		'BC.field.DisplayField',
		'BC.i18n',
		'BC.i18n.Localizator',
		'BC.utils.ComponentConstants',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'BCCKE.HtmlEditor',
		'Ext.layout.Fit',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'Ext.menu.Menu',
		'SDSC.i18n',
		'SDSC.view.community.article.ArticleDetailController',
		'SDSC.view.community.article.ArticleDetailViewModel',
		'SDSC.view.component.ImageBox'
	],

	padding: 10,

	controller: 'sdscArticleDetailController',
	viewModel: { type: 'sdscArticleDetailViewModel' },

	/**
	 * @event articleReplyPrepared
	 * Fires whenever article should be created
	 *
	 * @param {SDSC.community.widgets.forum.article.ArticleDetail} cmp detail
	 * @param {String} article text
	 */

	/**
	 * @event articleDeletion
	 * Fires whenever article is removed
	 *
	 * @param {SDSC.community.widgets.forum.article.ArticleDetail} cmp detail
	 * @param {Object} record article record
	 */

	config: {
		article: null,
		layoutIdent: null
	},

	flex: 1,
	layout: 'hbox',


	updateLayoutIdent: function (layoutIdent) {
		this.getViewModel().set('layoutIdent', layoutIdent);
	},

	updateArticle: function (article) {
		var me = this,
			vm = this.lookupViewModel(),
			userProfileLink;

		vm.set('article', article);

		if (article) {
			if (!Ext.isEmpty(article.data.likeCount)) {
				article.data.likeCount = '' + article.data.likeCount;
			}

			if (article.getAuthor().get('memberViewingPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				userProfileLink = BC.utils.LinkUtils.generateLink(article.getAuthor().get('displayName'), function () {
					me.lookupController().redirectTo(article.getAuthor(), true);
				});
			} else {
				userProfileLink = article.getAuthor().get('displayName');
			}

			vm.set('userProfileLink', userProfileLink)
		}

	},

	items: [
		{
			padding: '0 0 0 20',
			items: [
				{
					/** @type {SDSC.view.component.ImageBox} */
					xtype: 'sdscImageBox',
					bind: {
						imageId: '{article.author.memberImageId}'
					}
				},
				{
					style: 'text-align: center',
					bind: {
						html: '{userProfileLink}'
					}
				},
				{
					style: 'text-align: center',
					bind: {
						html: '{article.author.articleCount} Beiträge'
					}
				}
			]
		},
		{
			layout: 'vbox',
			padding: 10,
			flex: 1,
			items: [
				{
					layout: 'hbox',
					items: [
						{
							xtype: 'container',
							layout: 'vbox',
							items: [
								{
									xtype: 'bcDisplayField',
									label: SDSC.i18n.text.ERSTELLT_AM_,
									width: 300,
									labelWidth: 130,
									renderer: function (date) {
										date = BC.utils.DateUtils.formatDate(date, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds);
										date = date + ' ' + SDSC.i18n.text.UHR;
										return date
									},
									bind: {
										value: '{article.createdAt}',
										hidden: '{!article.createdAt}'
									}
								},
								{
									xtype: 'bcDisplayField',
									label: SDSC.i18n.text.ZULETZT_GEANDERT_AM_,
									width: 300,
									labelWidth: 130,
									renderer: function (date) {
										date = BC.utils.DateUtils.formatDate(date, BC.utils.ComponentConstants.dateFormat.dateTimeWithoutSeconds);
										date = date + ' ' + SDSC.i18n.text.UHR;
										return date
									},
									hidden: true,
									bind: {
										value: '{article.changedAt}',
										hidden: '{!article.changedAt}'
									}
								}
							]
						},
						BC.Button.createButtonEdit({
							text: '',
							height: 34,
							handler: function () {
								var c = this.lookupController(),
									editorCmp = c.getView().lookupReference('editor');

								editorCmp.setEditing(true);
								c.onEdit.apply(c, arguments);
							},
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{editButtonBehavior.hidden}',
								disabled: '{editButtonBehavior.disabled}'
							}
						}),
						BC.Button.createButtonSave({
							text: '',
							ui: 'action round',
							cls: 'default-button-margin-left',
							height: 34,
							width: 34,
							handler: 'onSave',
							hidden: true,
							bind: {
								hidden: '{!article._editing}'
							}
						}),
						BC.Button.createButtonCancel({
							text: '',
							ui: 'grey round',
							cls: 'default-button-margin-left',
							height: 34,
							width: 34,
							handler: 'onCancel',
							hidden: true,
							bind: {
								hidden: '{!article._editing}'
							}
						}),
						BC.Button.createButtonDelete({
							text: '',
							cls: 'default-button-margin-left',
							height: 34,
							handler: 'onDelete',
							hidden: true,
							disabled: true,
							bind: {
								hidden: '{deleteButtonBehavior.hidden}',
								disabled: '{deleteButtonBehavior.disabled}'
							}
						}),
						{
							flex: 1
						},
						BC.Button.createButtonOk({
							ui: 'like',
							iconCls: 'base-font-size x-fas fa-thumbs-up',
							handler: 'onArticleLike',
							cls: 'default-button-margin-left',
							height: 34,
							disabled: true,
							bind: {
								disabled: '{likeButtonBehavior.disabled}',
								hidden: '{articleData._editing}',
								text: '{article.likeCount}'
							}
						}),
						BC.Button.createButtonOk({
							text: '',
							iconCls: 'x-fal fa-flag base-font-size',
							height: 34,
							cls: 'default-button-margin-left',
							handler: 'onSendComplaintEmail'
						})
					]
				},
				{
					xtype: 'container',
					layout: 'fit',
					cls: 'highlight-editor',
					items: [{
						xtype: 'bcckeHtmlEditor',
						reference: 'editor',
						padding: '5 20 20 20',
						style: {
							backgroundColor: 'transparent',
							'user-select': 'text',
							'-ms-user-select': 'text'
						},
						plugins: {
							sdscImageUploadPlugin: true
						},
						bind: {
							value: '{article.text}',
							editing: '{article._editing}'
						},
						contextMenu: {
							xtype: 'menu',
							items: [{
								xtype: 'button',
								width: 120,
								text: SDSC.i18n.text.KEY58,
								iconCls: 'fa fa-quote-left',
								handler: 'onQuote'
							}]
						},
						listeners: {
							editorLoaded: function () {
								var iframes = document.getElementsByTagName("iframe");
								for (var i = 0; i < iframes.length; i++) {
									var iframeEl = iframes[i],
										contentDocument = iframeEl.contentDocument;

									if (contentDocument && contentDocument.children) {
										// iframeEl.className = iframeEl.className + ' aifreTest';
										var iFrameBody = contentDocument.children[0];
										if (iFrameBody && iFrameBody.parentNode && iFrameBody.parentNode.styleSheets[0]) {
											iFrameBody.parentNode.styleSheets[0].insertRule('body {background-color: #FFFFA5 !important}', 0);
										}
									}

								}
							},
							dragend: {
								element: 'element',
								fn: function (e) {
									var selection;
									e.preventDefault();
									if (window.getSelection && (selection = window.getSelection().toString())) { // all modern browsers and IE9+
										this.component.lookupViewModel().set('textSelection', selection);
										this.component.up().add({
											xtype: 'menu',
											cls: 'article-detail-menu',
											items: [{
												xtype: 'button',
												ui: 'action round',
												width: 120,
												text: SDSC.i18n.text.KEY58,
												iconCls: 'fa fa-quote-left',
												handler: 'onQuote'
											}]
										}).showAt(e.getXY());
									}
								}
							}
						}
					}]
				},
				{
					height: 1,
					style: 'background-color: black'
				},
				{
					style: {
						fontStyle: 'italic',
						whiteSpace: 'pre'
					},
					bind: {
						html: '{article.author.signature:htmlEncode}'
					}
				}
			]
		}
	]
});
