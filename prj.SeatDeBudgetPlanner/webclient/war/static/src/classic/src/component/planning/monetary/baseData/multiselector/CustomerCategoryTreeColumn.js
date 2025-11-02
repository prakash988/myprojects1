/**
 * Customer Category Tree Column
 *
 * @author Vivek.gn
 * @since 04-09-2020
 */
Ext.define('SDBP.component.planning.monetary.baseData.multiselector.CustomerCategoryTreeColumn', {
    extend: 'Ext.tree.Column',
	alias: 'widget.sdbpCustomTreeColumn',


	tdCls: Ext.baseCSSPrefix + 'grid-cell-treecolumn',

	autoLock: true,
	lockable: false,
	draggable: false,
	hideable: false,

	iconCls: Ext.baseCSSPrefix + 'tree-icon',
	checkboxCls: Ext.baseCSSPrefix + 'tree-checkbox',
	elbowCls: Ext.baseCSSPrefix + 'tree-elbow',
	expanderCls: Ext.baseCSSPrefix + 'tree-expander',
	textCls: Ext.baseCSSPrefix + 'tree-node-text',
	innerCls: Ext.baseCSSPrefix + 'grid-cell-inner-treecolumn',
	customIconCls: Ext.baseCSSPrefix + 'tree-icon-custom',
	isTreeColumn: true,

	/* eslint-disable indent, max-len */
	/* Below Tpl is added to disable checkboxes based on Selectable flag*/
	cellTpl: [
		'<tpl for="lines">',
		'<div class="{parent.childCls} {parent.elbowCls}-img ',
		'{parent.elbowCls}-<tpl if=".">line<tpl else>empty</tpl>" role="presentation"></div>',
		'</tpl>',
		'<div class="{childCls} {elbowCls}-img {elbowCls}',
		'<tpl if="isLast">-end</tpl><tpl if="expandable">-plus {expanderCls}</tpl>" role="presentation"></div>',
		'<tpl if="checked !== null">',
		'<tpl if="selectable === true">',
		'<div role="button" {ariaCellCheckboxAttr}',
		' class="{childCls} {checkboxCls}<tpl if="checked"> {checkboxCls}-checked</tpl>"></div>',
		'<tpl else>',
		// '<div role="button" {ariaCellCheckboxAttr}',
		// ' class="{childCls} {checkboxCls}<tpl if="checked"> {checkboxCls}-disabled</tpl>"></div>',
		'</tpl>',
		'</tpl>',
		'<tpl if="glyph">',
		'<span class="{baseIconCls}" ',
		'<tpl if="glyphFontFamily">',
		'style="font-family:{glyphFontFamily}"',
		'</tpl>',
		'>{glyph}</span>',
		'<tpl else>',
		'<tpl if="icon">',
		'<img src="{blankUrl}"',
		'<tpl else>',
		'<div',
		'</tpl>',
		' role="presentation" class="{childCls} {baseIconCls} {customIconCls} ',
		'{baseIconCls}-<tpl if="leaf">leaf<tpl else><tpl if="expanded">parent-expanded<tpl else>parent</tpl></tpl> {iconCls}" ',
		'<tpl if="icon">style="background-image:url({icon})"/><tpl else>></div></tpl>',
		'</tpl>',
		'<tpl if="href">',
		'<a href="{href}" role="link" target="{hrefTarget}" class="{textCls} {childCls}">{value}</a>',
		'<tpl else>',
		'<span class="{textCls} {childCls}">{value}</span>',
		'</tpl>'
	],


	initComponent: function() {
		var me = this;

		me.callParent();
	},

	initTemplateRendererData: function(value, metaData, record, rowIdx, colIdx, store, view) {
		var me = this,
			innerRenderer = me.innerRenderer,
			data = record.data,
			parent = record.parentNode,
			rootVisible = view.rootVisible,
			lines = [],
			parentData,
			glyph,
			glyphFontFamily;

		while (parent && (rootVisible || parent.data.depth > 0)) {
			parentData = parent.data;
			lines[rootVisible ? parentData.depth : parentData.depth - 1] =
				parent.isLastVisible() ? 0 : 1;
			parent = parent.parentNode;
		}

		// Clear down metadata properties which may be set by the user renderer
		// because we apply them if we find them set, and the metedata property
		// is a static object owned by the View.
		// metaData may not be present if the column is being rendered through a
		// default renderer with no extra params.
		if (metaData) {
			metaData.iconCls = metaData.icon = metaData.glyph = null;
		}
		else {
			metaData = {};
		}

		// Call renderer now so that we can use metaData properties that it may set.
		value = innerRenderer ? innerRenderer.apply(me.rendererScope, arguments) : value;

		// If a glyph was specified, then
		// transform glyph to the useful parts
		glyph = metaData.glyph || data.glyph;

		if (glyph) {
			glyph = Ext.Glyph.fly(glyph);
			glyphFontFamily = glyph.fontFamily;
			glyph = glyph.character;
		}

		return {
			record: record,
			baseIconCls: me.iconCls,
			customIconCls: (data.icon || data.iconCls) ? me.customIconCls : '',
			glyph: glyph,
			glyphFontFamily: glyphFontFamily,
			iconCls: metaData.iconCls || data.iconCls,
			icon: metaData.icon || data.icon,
			checkboxCls: me.checkboxCls,
			checked: data.checked,
			selectable: data.selectable,
			elbowCls: me.elbowCls,
			expanderCls: me.expanderCls,
			textCls: me.textCls,
			leaf: data.leaf,
			expandable: record.isExpandable(),
			expanded: data.expanded,
			isLast: record.isLastVisible(),
			blankUrl: Ext.BLANK_IMAGE_URL,
			href: data.href,
			hrefTarget: data.hrefTarget,
			lines: lines,
			metaData: metaData,
			// subclasses or overrides can implement a getChildCls() method, which can
			// return an extra class to add to all of the cell's child elements (icon,
			// expander, elbow, checkbox).  This is used by the rtl override to add the
			// "x-rtl" class to these elements.
			childCls: me.getChildCls ? me.getChildCls() + ' ' : '',
			value: value || store.defaultRootText
		};
	}
});