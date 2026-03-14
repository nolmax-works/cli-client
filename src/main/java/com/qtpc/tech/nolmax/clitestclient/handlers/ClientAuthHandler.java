package com.qtpc.tech.nolmax.clitestclient.handlers;

import com.qtpc.tech.nolmax.proto.AuthRequest;
import com.qtpc.tech.nolmax.proto.ChatPacket;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

public class ClientAuthHandler extends SimpleChannelInboundHandler<ChatPacket> {

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        System.out.println("Sending authentication packet to server....");

        AuthRequest requestAuth = AuthRequest.newBuilder().setToken("123456").build(); // should now yield an error code 1
        ChatPacket requestPacket = ChatPacket.newBuilder().setAuthRequest(requestAuth).build();
        ctx.writeAndFlush(requestPacket);
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, ChatPacket packet) throws Exception {
        if (packet.hasAuthResponse()) {
            int errorCode = packet.getAuthResponse().getErrorCode();
            System.out.println("Received error code: " + errorCode);
        }
    }
}