import AgoraRTC, { 
  IAgoraRTCClient, 
  ICameraVideoTrack, 
  IMicrophoneAudioTrack,
  IRemoteVideoTrack,
  IRemoteAudioTrack,
  UID
} from 'agora-rtc-sdk-ng';

export interface AgoraConfig {
  appId: string;
  token?: string;
  channel: string;
  uid?: UID;
}

export interface VideoCallParticipant {
  uid: UID;
  name: string;
  role: 'host' | 'audience';
  hasVideo: boolean;
  hasAudio: boolean;
}

export interface CallSession {
  id: string;
  channelName: string;
  participants: VideoCallParticipant[];
  startTime: Date;
  duration?: number;
  status: 'waiting' | 'active' | 'ended';
  type: 'demo' | 'support' | 'consultation';
}

export class AgoraService {
  private client: IAgoraRTCClient | null = null;
  private localVideoTrack: ICameraVideoTrack | null = null;
  private localAudioTrack: IMicrophoneAudioTrack | null = null;
  private remoteUsers: Map<UID, { videoTrack?: IRemoteVideoTrack; audioTrack?: IRemoteAudioTrack }> = new Map();

  constructor(private appId: string) {
    // Initialize Agora client
    this.client = AgoraRTC.createClient({ 
      mode: 'rtc', 
      codec: 'vp8' 
    });
  }

  /**
   * Initialize the video call
   */
  async initializeCall(config: AgoraConfig): Promise<boolean> {
    try {
      if (!this.client) {
        throw new Error('Agora client not initialized');
      }

      // Set up event listeners
      this.setupEventListeners();

      // Join the channel
      await this.client.join(
        config.appId,
        config.channel,
        config.token || null,
        config.uid || null
      );

      return true;
    } catch (error) {
      console.error('Failed to initialize call:', error);
      return false;
    }
  }

  /**
   * Create and publish local tracks
   */
  async enableCamera(): Promise<boolean> {
    try {
      if (!this.client) return false;

      // Create local video and audio tracks
      [this.localAudioTrack, this.localVideoTrack] = await AgoraRTC.createMicrophoneAndCameraTracks();

      // Publish local tracks
      await this.client.publish([this.localAudioTrack, this.localVideoTrack]);

      return true;
    } catch (error) {
      console.error('Failed to enable camera:', error);
      return false;
    }
  }

  /**
   * Disable camera
   */
  async disableCamera(): Promise<void> {
    try {
      if (this.localVideoTrack) {
        this.localVideoTrack.stop();
        this.localVideoTrack.close();
        this.localVideoTrack = null;
      }

      if (this.client && this.localVideoTrack) {
        await this.client.unpublish([this.localVideoTrack]);
      }
    } catch (error) {
      console.error('Failed to disable camera:', error);
    }
  }

  /**
   * Toggle microphone
   */
  async toggleMicrophone(enabled: boolean): Promise<boolean> {
    try {
      if (!this.localAudioTrack) return false;

      await this.localAudioTrack.setEnabled(enabled);
      return true;
    } catch (error) {
      console.error('Failed to toggle microphone:', error);
      return false;
    }
  }

  /**
   * Toggle camera
   */
  async toggleCamera(enabled: boolean): Promise<boolean> {
    try {
      if (!this.localVideoTrack) return false;

      await this.localVideoTrack.setEnabled(enabled);
      return true;
    } catch (error) {
      console.error('Failed to toggle camera:', error);
      return false;
    }
  }

  /**
   * Get local video track for rendering
   */
  getLocalVideoTrack(): ICameraVideoTrack | null {
    return this.localVideoTrack;
  }

  /**
   * Get remote video track for a user
   */
  getRemoteVideoTrack(uid: UID): IRemoteVideoTrack | undefined {
    return this.remoteUsers.get(uid)?.videoTrack;
  }

  /**
   * Get all remote users
   */
  getRemoteUsers(): UID[] {
    return Array.from(this.remoteUsers.keys());
  }

  /**
   * Leave the channel and clean up
   */
  async leaveCall(): Promise<void> {
    try {
      // Stop and close local tracks
      if (this.localAudioTrack) {
        this.localAudioTrack.stop();
        this.localAudioTrack.close();
        this.localAudioTrack = null;
      }

      if (this.localVideoTrack) {
        this.localVideoTrack.stop();
        this.localVideoTrack.close();
        this.localVideoTrack = null;
      }

      // Clear remote users
      this.remoteUsers.clear();

      // Leave the channel
      if (this.client) {
        await this.client.leave();
      }
    } catch (error) {
      console.error('Failed to leave call:', error);
    }
  }

  /**
   * Set up event listeners for the client
   */
  private setupEventListeners(): void {
    if (!this.client) return;

    // User joined
    this.client.on('user-joined', (user) => {
      console.log('User joined:', user.uid);
      this.remoteUsers.set(user.uid, {});
    });

    // User left
    this.client.on('user-left', (user) => {
      console.log('User left:', user.uid);
      this.remoteUsers.delete(user.uid);
    });

    // User published video/audio
    this.client.on('user-published', async (user, mediaType) => {
      await this.client!.subscribe(user, mediaType);
      console.log('User published:', user.uid, mediaType);

      const remoteUser = this.remoteUsers.get(user.uid) || {};

      if (mediaType === 'video') {
        remoteUser.videoTrack = user.videoTrack;
      } else if (mediaType === 'audio') {
        remoteUser.audioTrack = user.audioTrack;
        // Play remote audio
        user.audioTrack?.play();
      }

      this.remoteUsers.set(user.uid, remoteUser);
    });

    // User unpublished video/audio
    this.client.on('user-unpublished', (user, mediaType) => {
      console.log('User unpublished:', user.uid, mediaType);

      const remoteUser = this.remoteUsers.get(user.uid);
      if (remoteUser) {
        if (mediaType === 'video') {
          remoteUser.videoTrack = undefined;
        } else if (mediaType === 'audio') {
          remoteUser.audioTrack = undefined;
        }
        this.remoteUsers.set(user.uid, remoteUser);
      }
    });

    // Connection state changed
    this.client.on('connection-state-change', (curState, revState) => {
      console.log('Connection state changed:', curState, revState);
    });

    // Network quality
    this.client.on('network-quality', (stats) => {
      console.log('Network quality:', stats);
    });
  }

  /**
   * Generate a channel name for a specific call type
   */
  static generateChannelName(type: 'demo' | 'support' | 'consultation', id: string): string {
    return `leo7g_${type}_${id}_${Date.now()}`;
  }

  /**
   * Check if Agora is supported in the current browser
   */
  static checkSystemRequirements(): boolean {
    return AgoraRTC.checkSystemRequirements();
  }

  /**
   * Get available cameras
   */
  static async getCameras(): Promise<MediaDeviceInfo[]> {
    return await AgoraRTC.getCameras();
  }

  /**
   * Get available microphones
   */
  static async getMicrophones(): Promise<MediaDeviceInfo[]> {
    return await AgoraRTC.getMicrophones();
  }
}