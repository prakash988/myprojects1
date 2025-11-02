/**
 * SDBP HtmlEditorField customization
 *
 * @author petr.darbujan
 * @since 27.09.2022
 */
Ext.define('SDBP.component.HtmlEditorField', {
	extend: 'BC.component.form.HtmlEditorField',
	alias: 'widget.sdbpHtmlEditorField',

	enableDefaultHighlightOnly: true,
	enableSourceEdit: false,

	createToolbar: function () {
		this.toolbar = Ext.widget(this.getToolbarCfg());

		return this.toolbar;
	},

	getToolbarCfg: function () {
		var me = this,
			items = [],
			i,
			tipsEnabled = Ext.quickTipsActive && Ext.tip.QuickTipManager.isEnabled(),
			baseCSSPrefix = Ext.baseCSSPrefix,
			undef;

		function btn(id, toggle, handler) {
			return Ext.merge({
				itemId: id,
				cls: baseCSSPrefix + 'btn-icon',
				iconCls: baseCSSPrefix + 'edit-' + id,
				enableToggle: toggle !== false,
				scope: me,
				handler: handler || me.relayBtnCmd,
				clickEvent: 'mousedown',
				tooltip: tipsEnabled ? me.buttonTips[id] : undef,
				overflowText: me.buttonTips[id].title || undef,
				tabIndex: -1
			}, me.buttonDefaults);
		}

		if (me.enableFormat) {
			items.push(
				btn('bold'),
				btn('italic'),
				btn('underline')
			);
		}

		if (me.enableDefaultHighlightOnly) {
			items.push(
				'-', Ext.merge({
					itemId: 'backcolor',
					cls: baseCSSPrefix + 'btn-icon',
					iconCls: baseCSSPrefix + 'edit-backcolor',
					overflowText: me.buttonTips.backcolor.title,
					tooltip: tipsEnabled ? me.buttonTips.backcolor || undef : undef,
					tabIndex: -1,
					menu: Ext.widget('menu', {
						plain: true,
						items: [{
							xtype: 'colorpicker',
							initialConfig: {
								colors: ['FCC167', 'FFFFFF'],
								value: 'FCC167', 	// signal-orange-500 as per vwg GroupUI
								plain: true,
								allowReselect: true,
								clickEvent: 'mousedown',
								handler: function (cp, color) {
									if (Ext.isGecko) {
										me.execCmd('useCSS', false);
										me.execCmd('hilitecolor', '#' + color);
										me.execCmd('useCSS', true);
										me.deferFocus();
									} else {
										// eslint-disable-next-line max-len
										me.relayCmd(Ext.isOpera ? 'hilitecolor' : 'backcolor', Ext.isWebKit || Ext.isIE || Ext.isEdge || Ext.isOpera ? '#' + color : color);
									}

									this.up('menu').hide();
								}
							},
						}]
					})
				}, me.buttonDefaults)
			);
		}

		if (me.enableAlignments) {
			items.push(
				'-',
				btn('justifyleft'),
				btn('justifycenter'),
				btn('justifyright')
			);
		}

		if (me.enableLists) {
			items.push(
				'-',
				btn('insertorderedlist'),
				btn('insertunorderedlist')
			);
		}

		// Everything starts disabled.
		for (i = 0; i < items.length; i++) {
			if (items[i].itemId !== 'sourceedit') {
				items[i].disabled = true;
			}
		}

		// build the toolbar
		// Automatically rendered in Component.afterRender's renderChildren call
		return {
			xtype: 'toolbar',
			defaultButtonUI: me.defaultButtonUI,
			cls: Ext.baseCSSPrefix + 'html-editor-tb',
			enableOverflow: true,
			items: items,

			// stop form submits
			listeners: {
				click: function (e) {
					e.preventDefault();
				},
				element: 'el'
			}
		};
	},

});