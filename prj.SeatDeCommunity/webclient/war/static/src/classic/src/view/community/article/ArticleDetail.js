/**
 * Article detail implementation.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.view.community.article.ArticleDetail', {
	extend: 'Ext.Container',
	alias: 'widget.sdscArticleDetail',

	requires: [
		'BC.component.Button',
		'BCCKE.HtmlEditor',
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.Fit',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.menu.Menu',
		'SDSC.component.community.member.MemberImageBox',
		'SDSC.i18n',
		'SDSC.modelGen.community.article.ArticleInfoOTOModel',
		'SDSC.modelGen.community.article.ArticleItemOTOModel',
		'SDSC.modelGen.community.member.MemberExtendedInfoOTOModel',
		'SDSC.plugin.ImageUploadPlugin',
		'SDSC.view.community.article.ArticleDetailController',
		'SDSC.view.community.article.ArticleDetailViewModel'
	],

	uses: [
		'SDSC.EnumMetadata'
	],

	controller: 'sdscArticleDetailController',
	viewModel: { type: 'sdscArticleDetailViewModel' },

	defaultBindProperty: 'articleData',

	config: {
		/**
		 * @cfg {SDSC.model.community.article.ArticleItemModel}
		 */
		articleData: undefined
	},

	updateArticleData: function (data) {
		var vm = this.getViewModel();
		vm.set('author', data.getAuthor());
		vm.set('articleData', data);
	},

	layout: {
		type: 'hbox',
		align: 'stretch'
	},
	items: [{
		xtype: 'container',
		items: [{
			xtype: 'sdscMemberImageBox',
			margin: '0 0 5 0',
			bind: {
				memberImageId: '{author.' + SDSC.modelGen.community.member.MemberExtendedInfoOTOModel.metadata.memberImageId.name + '}'
			}
		}, {
			xtype: 'box',
			listeners: {
				click: 'onMemberLinkClick',
				element: 'el'
			},
			bind: {
				html: '{authorHtml}'
			}
		}, {
			xtype: 'box',
			tpl: '{.:integer} {[values == 1 ? SDSC.i18n.text.KEY6 : SDSC.i18n.text.KEY32]}',
			bind: {
				data: '{author.' + SDSC.modelGen.community.member.MemberExtendedInfoOTOModel.metadata.articleCount.name + '}'
			}
		}]
	}, {
		xtype: 'container',
		margin: '0 0 0 10',

		flex: 1,
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [{
			xtype: 'container',
			layout: 'hbox',
			items: [{
				xtype: 'box',
				style: {
					color: '#888'
				},
				bind: {
					html: SDSC.i18n.text.KEY14 + ' {articleData.' + SDSC.modelGen.community.article.ArticleInfoOTOModel.metadata.createdAt.name + ':dateTime}'
				}
			}, {
				xtype: 'box',
				style: {
					color: '#888'
				},
				hidden: true,
				bind: {
					hidden: '{!articleData.' + SDSC.modelGen.community.article.ArticleInfoOTOModel.metadata.changedAt.name + '}',
					html: ', ' + SDSC.i18n.text.KEY15 + ' {articleData.' + SDSC.modelGen.community.article.ArticleInfoOTOModel.metadata.changedAt.name + ':dateTime}'
				}
			}, BC.component.Button.createButtonEdit({
				text: '',
				ui: 'small',
				margin: '2 0 0 20',
				handler: function () {
					var c = this.lookupController(),
						editorCmp = c.getView().lookupReference('editor');a
					// Fixate the height during the editing process
					editorCmp.setHeight(editorCmp.getEditorHeight() + 100);
					c.onEdit.apply(c, arguments);
				},
				hidden: true,
				disabled: true,
				bind: {
					hidden: '{editButtonBehavior.hidden}',
					disabled: '{editButtonBehavior.disabled}'
				}
			}), BC.component.Button.createButtonDelete({
				text: '',
				ui: 'small',
				margin: '2 0 0 10',
				handler: 'onDelete',
				hidden: true,
				disabled: true,
				bind: {
					hidden: '{deleteButtonBehavior.hidden}',
					disabled: '{deleteButtonBehavior.disabled}'
				}
			}), BC.component.Button.createButtonSave({
				text: '',
				margin: '0 0 0 20',
				handler: 'onSave',
				hidden: true,
				bind: {
					hidden: '{!articleData._editing}'
				}
			}), BC.component.Button.createButtonCancel({
				text: '',
				margin: '0 0 0 2',
				handler: 'onCancel',
				hidden: true,
				bind: {
					hidden: '{!articleData._editing}'
				}
			}), {
				xtype: 'box',
				flex: 1
			}, {
				xtype: 'button',
				margin: '0 0 0 5',
				text: '',
				iconCls: 'fa fa-thumbs-up',
				enableToggle: true,
				handler: 'onArticleLike',
				disabled: true,
				bind: {
					disabled: '{likeButtonBehavior.disabled}',
					hidden: '{articleData._editing}',
					text: '{articleData.' + SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.likeCount.name + ':integer}'
				}
			}, {
				xtype: 'button',
				margin: '0 0 0 2',
				text: '',
				tooltip: SDSC.i18n.text.KEY218,
				iconCls: 'fa fa-flag',
				handler: 'onSendComplaintEmail',
				hidden: true,
				bind: {
					hidden: '{abuseButtonHidden}'
				}
			}]
		}, {
			xtype: 'container',
			layout: 'fit',
			items: [{
				xtype: 'bcckeHtmlEditor',
				reference: 'editor',
				padding: '5 20 20 20',
				plugins: {
					ptype: 'sdscImageUploadPlugin',
					parentSelector: 'sdscArticleDetail'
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
					editorLoaded: 'onEditorChange',
					editorDestroyed: function () {
						var c = this.lookupController();
						// Unset the height and let the layouts do their work again
						this.setHeight(null);
						c.onEditorChange.apply(c, arguments);
					},
					dragend: {
						element: 'el',
						fn: function (e) {
							if (this.component.lookupViewModel().get('articleContext') === SDSC.EnumMetadata.community.ArticleContext.constants.FORUM.name) {
								var selection;
								e.preventDefault();
								if (window.getSelection && (selection = window.getSelection().toString())) { // all modern browsers and IE9+
									this.component.lookupViewModel().set('textSelection', selection);
									this.component.contextMenu.showAt(e.getXY());
								}
							}
						}
					},
					afterrender: function () {
						this.contextMenu.floatParent = this;
						this.contextMenu = Ext.widget(this.contextMenu);
					}
				},
				style: {
					backgroundColor: 'transparent'
				},
				bind: {
					value: '{articleData.' + SDSC.modelGen.community.article.ArticleItemOTOModel.metadata.text.name + '}',
					editing: '{articleData._editing}'
				}
			}]
		}, {
			xtype: 'box',
			flex: 1,
			hidden: true,
			bind: {
				hidden: '{!author.' + SDSC.modelGen.community.member.MemberExtendedInfoOTOModel.metadata.signature.name + '}'
			}
		}, {
			xtype: 'box',
			padding: '10 0 0 5',
			hidden: true,
			style: {
				borderTop: '1px solid #aaa',
				fontStyle: 'italic',
				whiteSpace: 'pre'
			},
			bind: {
				html: '{author.' + SDSC.modelGen.community.member.MemberExtendedInfoOTOModel.metadata.signature.name + ':htmlEncode}',
				hidden: '{!author.' + SDSC.modelGen.community.member.MemberExtendedInfoOTOModel.metadata.signature.name + '}'
			}
		}]
	}]
});
