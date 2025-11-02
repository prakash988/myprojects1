/**
 * TODO - add description
 *
 * HPTASK PDA 21.10.2021 Remove this override when the project's dependencies will have been updated to lib.Sencha.bc.common 7.2+
 *
 * @author petr.darbujan
 * @since 21.10.2021
 */
Ext.define('SDBP.overrides.PermissionLevelable', {
	override: 'BC.mixin.component.PermissionLevelable',

	/**
	 * @param {String|null} [permissionLevel] string or item of {@link BC.EnumMetadata.permissionLevel}
	 */
	updatePermissionLevel: function (permissionLevel) {
		if (Ext.isEmpty(permissionLevel)) {
			return;
		}

		if (this.modeBehavior) {
			if (Ext.isEmpty(this.$modeBehavior)) {
				this.$modeBehavior = this.getModeBehavior();
			}
			this.setModeBehavior(BC.utils.BehaviorUtils.getMergedPermissionRestrictedModeBehavior(permissionLevel || 'HIDDEN', this.$modeBehavior));

			//If the component doen't have set its "mode" then its behavoir won't be recalculated form its "modeBehavior"
			// (The component has a "modeBehavior" but it doesn't have a parent component - modeHolder)
			// = if component's mode is unknown component's behavior must be set now/here
			if (!Ext.isEmpty(this.mode)) {
				return;
			}
		}

		var behavior = BC.utils.BehaviorUtils.behaviors[BC.utils.CommonUtils.getPermissionValue(permissionLevel)];

		if (behavior) {
			this.setBehavior(behavior);
		}
	}

});