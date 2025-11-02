/**
 * List MultiSelector Search component
 *
 * @author Vivek.gn
 * @since 13-05-2020
 */
Ext.define('SDBP.component.multiselector.MultiSelectorSearch.ListMultiSelectorSearchWithAdd', {
	extend: 'BC.component.multiselector.MultiSelectorSearch',
	alias: 'widget.sdbpListMultiSelectorSearchWithAdd',
	requires: [
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.form.field.Text',
		'Ext.layout.container.HBox',
		'Ext.util.Filter',
		'SDBP.i18n'
	],

	/**
	 * @event newItem
	 * event fired if new item is creating
	 * @param {String} searchFieldValue Value from search textbox
	 * @param {Object} newItem Newly created item accesible for modification
	 * @param {SDBP.component.multiselector.MultiSelectorSearch.ListMultiSelectorSearchWithAdd} this
	 */

	/** @override of {@link Ext.view.MultiSelectorSearch#makeDockedItems} */
	makeDockedItems: function () {
		const me = this;
		return [
			{
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				style: 'backgroundColor: white',
				width: '100%',
				height: 24,
				items: [
					{
						xtype: 'textfield',
						reference: 'searchField',
						hideFieldLabel: true,
						emptyText: this.searchText,
						cls: Ext.baseCSSPrefix + 'multiselector-search-input',
						flex: 1,
						triggers: {
							clear: {
								cls: Ext.baseCSSPrefix + 'form-clear-trigger',
								handler: me.onClearSearch.bind(me),
								hidden: true
							}
						},
						listeners: {
							specialKey: me.onSpecialKey.bind(me),
							change: {
								fn: me.onSearchChange.bind(me),
								buffer: 300
							}
						}
					},
					{
						xtype: 'button',
						iconCls: 'icon-button-detailGrid-add',
						tooltip: SDBP.i18n.text.NEU,
						handler: me.onAddButtonClick.bind(me),
						padding: '3 7'
					}
				]
			}
		];
	},

	/**
	 * @override of {@link Ext.view.MultiSelectorSearch#onSpecialKey}
	 * @param {Ext.form.field.Base} field
	 * @param {Ext.event.Event} event
	 */
	onSpecialKey: function (field, event) {
		if (event.getKey() === event.ENTER) {
			event.preventDefault();
			return this.onAddButtonClick();
		}
	},

	/** @override of {@link Ext.view.MultiSelectorSearch#search} */
	search: function (text) {
		if (text) {
			this.searchFilter = new Ext.util.Filter({
				id: 'search',
				anyMatch: true,
				property: this.field,
				value: text
			});
		}
		this.callParent(arguments);
	},

	onAddButtonClick: function () {
		const searchGrid = this.lookupReference('searchGrid'),
			searchField = this.lookupReference('searchField'),
			searchFieldValue = searchField.getValue(),
			searchGridStore = searchGrid.getStore();

		if (!Ext.isEmpty(searchFieldValue)) {

			// if exists item with the same name, use it
			const matchingRecord = searchGridStore.findRecord(this.field, searchFieldValue, 0, false, false, true);

			if (matchingRecord) {
				searchGrid.getSelectionModel().select(matchingRecord, true);
			} else {
				//otherwise create a new one

				const model = searchGridStore.model,
					params = {};

				params[model.idProperty || 'id'] = Ext.Factory.dataIdentifier({ type: 'negative', id: 'sdbpListMultiSelectorSearchWithAdd' }).generate();
				params[this.field || 'text'] = searchFieldValue;

				const newRecord = Ext.create(model, params);

				if (this.hasListener('newItem')) {
					if (!this.fireEvent('newItem', searchFieldValue, newRecord, this))
						return;
				}

				searchGridStore.insert(0, newRecord);
				searchGrid.getSelectionModel().select(searchGridStore.getById(newRecord.getId()), true);
			}
		}
	}
});
