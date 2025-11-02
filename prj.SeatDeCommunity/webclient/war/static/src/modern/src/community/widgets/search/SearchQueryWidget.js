/**
 *
 * @author adam.dressler
 * @since 28.11.2018
 */
Ext.define('SDSC.community.widgets.search.SearchQueryWidget', {
	extend: 'SDSC.component.widget.AbstractWidget',
	alias: 'widget.sdscSearchQueryWidget',

	requires: [
		'BC.field.PrimitiveValueCombobox',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	viewModel: { type: 'sdscSearchQueryWidgetViewModel' },
	controller: /*  */ 'sdscSearchQueryWidgetViewController',

	title: SDSC.i18n.text.VERKAUFER_CLUB_DURCHSUCHUN,

	bodyPadding: 20,

	layout: 'vbox',
	items: [
		{
			xtype: 'bcPrimitiveValueCombobox',
			placeholder: SDSC.i18n.text.SUCHBEGRIFF,
			style: 'padding-bottom:0',
			bind: {
				value: '{searchQuery}',
				store: '{searchPhraseStore}'
			},
			flex: 1,
			queryParam: 'searchPattern',
			minChars: 2,
			hideTrigger: true,
			enableKeyEvents: true,
			autoSelect: false,
			queryCaching: false,
			listeners: {
				painted: function () {
					var me = this;
					this.el.dom.addEventListener("keyup", function (event) {
						// Number 13 is the "Enter" key on the keyboard
						if (event.keyCode === 13) {
							me.lookupController().executeSearch()
						}
					});
				}
			}
		},
		{
			xtype: 'button',
			margin: '10 0 0 0',
			ui: 'action round large',
			text: SDSC.i18n.text.SUCHE,
			handler: 'executeSearch'
		}
	],

	/**
	 * @param {SDSC.community.search.SearchQueryContextDataOTO}newData
	 */
	updateWidgetContextData: function (newData) {
		this.getViewModel().set('searchForumArticles', newData ? newData.searchForumArticles : true);
		this.getViewModel().set('searchGalleries', newData ? newData.searchGalleries : true);
		this.getViewModel().set('searchMembers', newData ? newData.searchMembers : true);
		this.getViewModel().set('searchQuery', newData ? newData.searchQuery : '');
	},

	updateSearchParams: function (searchParams) {
		var me = this,
			forumCheckbox = me.down('#forumCheckbox'),
			memberCheckbox = me.down('#memberCheckbox'),
			combo = me.down('#combo');

		if (Ext.isObject(searchParams)) {
			if (searchParams.searchMembers !== memberCheckbox.getValue()) {
				memberCheckbox.setValue(searchParams.searchMembers);
			}
			if (searchParams.searchForumArticles !== forumCheckbox.getValue()) {
				forumCheckbox.setValue(searchParams.searchForumArticles);
			}
			/* create and set galleriesCheckbox if necessary */
			if (searchParams.searchValue !== combo.getValue()) {
				combo.setValue(searchParams.searchValue);
			}
		}
	}
});