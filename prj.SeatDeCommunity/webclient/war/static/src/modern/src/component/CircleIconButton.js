/**
 *
 * @author adam.dressler
 * @since 21.01.2019
 */

Ext.define('SDSC.component.CircleIconButton', {
	extend: 'Ext.Button',
	alias: 'widget.sdscCircleIconButton',

	mixins: ['BC.mixin.BehaviorMixin'],

	ui: 'circle-icon',
	height: 34,
	width: 34,
	iconCls: 'x-fal fa-arrow-right base-font-size',
	cls: 'default-button-margin-left circle-icon-button',
	//margin: '0 0 0 5',

	config: {
		pressedIconCls: '',
		defaultIconCls: '',
		pressedTooltip: '',
		defaultTooltip: '',
		alwaysPressed: false
	},

	applyPressed: function (pressed) {
		if (this.getAlwaysPressed()) {
			this.toggleCls(this.pressedCls, true)
		}

		if (this.getPressedIconCls() && this.getDefaultIconCls()) {
			this.setIconCls(pressed ? this.getPressedIconCls() : this.getDefaultIconCls());
			this.toggleCls(this.pressedCls, pressed)
		}

		if (this.getPressedTooltip() && this.getDefaultTooltip()) {
			this.setTooltip(pressed ? this.getPressedTooltip() : this.getDefaultTooltip());
		}

		this.callParent(arguments);
	}
});